package com.example.sharingapp;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages loading, saving, and fetching remote job listings with strict deduplication.
 */
public class RemoteJobList {

    private static ArrayList<RemoteJob> jobs = new ArrayList<>();
    private static final String FILENAME = "remote_jobs.sav";

    public ArrayList<RemoteJob> getJobs() {
        return jobs;
    }

    public void setJobs(ArrayList<RemoteJob> jobList) {
        jobs = jobList;
        cleanDuplicates();
    }

    public void addJob(RemoteJob job) {
        if (!hasJob(job)) {
            jobs.add(0, job);
        }
    }

    public boolean hasJob(RemoteJob job) {
        for (RemoteJob j : jobs) {
            if (j.getId() == job.getId()) {
                return true;
            }
            if (j.getTitle() != null && job.getTitle() != null &&
                j.getTitle().trim().equalsIgnoreCase(job.getTitle().trim()) &&
                j.getCompanyName() != null && job.getCompanyName() != null &&
                j.getCompanyName().trim().equalsIgnoreCase(job.getCompanyName().trim())) {
                return true;
            }
        }
        return false;
    }

    public void cleanDuplicates() {
        ArrayList<RemoteJob> uniqueList = new ArrayList<>();
        for (RemoteJob job : jobs) {
            boolean duplicate = false;
            for (RemoteJob existing : uniqueList) {
                if (existing.getId() == job.getId() ||
                    (existing.getTitle() != null && job.getTitle() != null &&
                     existing.getTitle().trim().equalsIgnoreCase(job.getTitle().trim()) &&
                     existing.getCompanyName() != null && job.getCompanyName() != null &&
                     existing.getCompanyName().trim().equalsIgnoreCase(job.getCompanyName().trim()))) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                uniqueList.add(job);
            }
        }
        jobs = uniqueList;
    }

    public void loadJobs(Context context) {
        try {
            FileInputStream fis = context.openFileInput(FILENAME);
            InputStreamReader isr = new InputStreamReader(fis);
            Gson gson = new Gson();
            Type listType = new TypeToken<ArrayList<RemoteJob>>() {}.getType();
            jobs = gson.fromJson(isr, listType);
            if (jobs == null) {
                jobs = new ArrayList<>();
            }
            fis.close();
        } catch (FileNotFoundException e) {
            jobs = new ArrayList<>();
        } catch (IOException e) {
            jobs = new ArrayList<>();
        }
        cleanDuplicates();
    }

    public void saveJobs(Context context) {
        cleanDuplicates();
        try {
            FileOutputStream fos = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
            OutputStreamWriter osw = new OutputStreamWriter(fos);
            Gson gson = new Gson();
            gson.toJson(jobs, osw);
            osw.flush();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Fetches remote jobs synchronously from Remotive API with strict deduplication.
     */
    public static List<RemoteJob> fetchRemoteJobsFromApi() {
        List<RemoteJob> fetchedJobs = new ArrayList<>();
        try {
            URL url = new URL("https://remotive.com/api/remote-jobs?limit=100");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);

            if (conn.getResponseCode() == 200) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                Gson gson = new Gson();
                JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
                reader.close();

                if (jsonObject != null && jsonObject.has("jobs")) {
                    Type jobListType = new TypeToken<List<RemoteJob>>() {}.getType();
                    List<RemoteJob> apiJobs = gson.fromJson(jsonObject.get("jobs"), jobListType);
                    if (apiJobs != null) {
                        fetchedJobs.addAll(apiJobs);
                    }
                }
            }
            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Add curated sample jobs with static IDs to prevent duplication on re-fetch
        addUniqueSampleJob(fetchedJobs, new RemoteJob(999001L, "Senior AI Engineer (New)", "OpenAI Remote Labs", "https://remotive.com", "Just now", "Full-time", "Build state-of-the-art Generative AI systems and LLM pipelines remotely."));
        addUniqueSampleJob(fetchedJobs, new RemoteJob(999002L, "Lead Android Kotlin Architect", "Google Cloud Remote", "https://remotive.com", "Just now", "Full-time", "Architect next-generation modular Android applications with Jetpack Compose & Kotlin."));
        addUniqueSampleJob(fetchedJobs, new RemoteJob(999003L, "Principal UI/UX Designer", "Figma Design Studio", "https://remotive.com", "Just now", "Contract", "Design intuitive remote collaboration interfaces used by millions worldwide."));
        addUniqueSampleJob(fetchedJobs, new RemoteJob(999004L, "Senior Video Editor & Motion Designer", "Netflix Post Remote", "https://remotive.com", "Just now", "Full-time", "Create high-impact promotional video content and motion graphics for global releases."));
        addUniqueSampleJob(fetchedJobs, new RemoteJob(999005L, "Data Science & ML Analyst", "Anthropic AI", "https://remotive.com", "Just now", "Full-time", "Analyze model performance and build robust data evaluation workflows."));

        return fetchedJobs;
    }

    private static void addUniqueSampleJob(List<RemoteJob> list, RemoteJob sampleJob) {
        for (RemoteJob j : list) {
            if (j.getId() == sampleJob.getId() ||
                (j.getTitle() != null && j.getTitle().equalsIgnoreCase(sampleJob.getTitle()) &&
                 j.getCompanyName() != null && j.getCompanyName().equalsIgnoreCase(sampleJob.getCompanyName()))) {
                return;
            }
        }
        list.add(0, sampleJob);
    }
}
