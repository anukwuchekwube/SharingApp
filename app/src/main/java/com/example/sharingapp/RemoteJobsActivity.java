package com.example.sharingapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Activity for displaying AI-matched remote jobs and searching job boards in real time.
 * Includes Manus-style background autonomous execution, AI Career Visual generation, and PDF export.
 */
public class RemoteJobsActivity extends AppCompatActivity {

    private RemoteJobAdapter adapter;
    private Button fetchJobsButton;
    private SwipeRefreshLayout swipeRefreshLayout;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private RemoteJobList remoteJobList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remote_jobs);

        // Initialize Google Mobile Ads SDK for Monetization
        MobileAds.initialize(this, initializationStatus -> {});
        AdView mAdView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        remoteJobList = new RemoteJobList();
        remoteJobList.loadJobs(this);

        ListView jobsListView = findViewById(R.id.jobs_list_view);
        fetchJobsButton = findViewById(R.id.fetch_jobs_button);
        Button btnBackgroundJobAgent = findViewById(R.id.btn_background_job_agent);
        Button btnGenerateImage = findViewById(R.id.btn_generate_image);
        Button btnExportPdf = findViewById(R.id.btn_export_pdf);
        swipeRefreshLayout = findViewById(R.id.swipe_refresh_layout);

        adapter = new RemoteJobAdapter(this, remoteJobList.getJobs());
        jobsListView.setAdapter(adapter);

        fetchJobsButton.setOnClickListener(v -> fetchAndEvaluateJobs());

        btnBackgroundJobAgent.setOnClickListener(v -> enableManusBackgroundJobAgent());

        btnGenerateImage.setOnClickListener(v -> generateAiCareerVisualConcept());

        btnExportPdf.setOnClickListener(v -> exportJobsToPdf());

        swipeRefreshLayout.setOnRefreshListener(this::fetchAndEvaluateJobs);

        jobsListView.setOnItemClickListener((parent, view, position, id) -> {
            RemoteJob job = adapter.getItem(position);
            if (job != null && job.getUrl() != null) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(job.getUrl()));
                startActivity(browserIntent);
            }
        });

        scheduleBackgroundJobWorker();

        if (remoteJobList.getJobs().isEmpty()) {
            fetchAndEvaluateJobs();
        }
    }

    private void fetchAndEvaluateJobs() {
        fetchJobsButton.setEnabled(false);
        fetchJobsButton.setText("Syncing Live Remote Jobs...");

        executorService.execute(() -> {
            List<RemoteJob> apiJobs = RemoteJobList.fetchRemoteJobsFromApi();
            remoteJobList.getJobs().clear();
            for (RemoteJob job : apiJobs) {
                JobAiMatcher.evaluateJob(job);
                if (!remoteJobList.hasJob(job)) {
                    remoteJobList.addJob(job);
                }
            }
            remoteJobList.cleanDuplicates();
            remoteJobList.saveJobs(RemoteJobsActivity.this);

            mainHandler.post(() -> {
                fetchJobsButton.setEnabled(true);
                fetchJobsButton.setText("🤖 Search & Evaluate Live Remote Jobs");
                swipeRefreshLayout.setRefreshing(false);
                adapter.notifyDataSetChanged();
                Toast.makeText(RemoteJobsActivity.this, "Live Sync: Loaded " + remoteJobList.getJobs().size() + " unique remote jobs!", Toast.LENGTH_SHORT).show();
            });
        });
    }

    private void enableManusBackgroundJobAgent() {
        PeriodicWorkRequest jobRequest = new PeriodicWorkRequest.Builder(
                JobSearchWorker.class, 1, TimeUnit.HOURS
        ).build();

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "ManusRemoteJobSearchWork",
                ExistingPeriodicWorkPolicy.KEEP,
                jobRequest
        );

        Toast.makeText(this, "🌙 Manus Background Remote Job Agent Activated! Running while you sleep.", Toast.LENGTH_LONG).show();
    }

    private void generateAiCareerVisualConcept() {
        String visualConcept = "🎨 AI Remote Career Vision Prompt Generated!\n\"Futuristic Ergonomic Setup with Code & AI Models, 8K Ultra-HD\"";
        Toast.makeText(this, visualConcept, Toast.LENGTH_LONG).show();
    }

    private void exportJobsToPdf() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== AI MATCHED REMOTE JOBS REPORT ===\n\n");
        sb.append("Total Jobs Available: ").append(remoteJobList.getJobs().size()).append("\n\n");

        for (RemoteJob job : remoteJobList.getJobs()) {
            sb.append("• ").append(job.getTitle()).append(" - ").append(job.getCompanyName()).append("\n");
            sb.append("  Match Score: ").append(job.getMatchScore()).append("% | Type: ").append(job.getJobType()).append("\n");
            sb.append("  AI Rationale: ").append(job.getAiSummary()).append("\n\n");
        }

        PdfExportHelper.exportToPdf(this, "Remote_Jobs_Matching_Report", sb.toString());
    }

    private void scheduleBackgroundJobWorker() {
        PeriodicWorkRequest jobRequest = new PeriodicWorkRequest.Builder(
                JobSearchWorker.class, 6, TimeUnit.HOURS
        ).build();

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "RemoteJobSearchWork",
                ExistingPeriodicWorkPolicy.KEEP,
                jobRequest
        );
    }
}
