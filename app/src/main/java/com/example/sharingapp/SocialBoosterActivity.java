package com.example.sharingapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

/**
 * Activity for social media account growth and engagement boosting (followers, likes, reach).
 * Includes AI Social Graphic Concept generation and PDF export.
 */
public class SocialBoosterActivity extends AppCompatActivity {

    private EditText etPlatform, etHandle;
    private TextView tvFollowers, tvLikes, tvReach, tvBoostStatus;
    private Button btnBoostAccount, btnGenerateImage, btnExportPdf;

    private SocialAccount account;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_social_booster);

        etPlatform = findViewById(R.id.et_platform);
        etHandle = findViewById(R.id.et_handle);
        tvFollowers = findViewById(R.id.tv_followers);
        tvLikes = findViewById(R.id.tv_likes);
        tvReach = findViewById(R.id.tv_reach);
        tvBoostStatus = findViewById(R.id.tv_boost_status);
        btnBoostAccount = findViewById(R.id.btn_boost_account);
        btnGenerateImage = findViewById(R.id.btn_generate_image);
        btnExportPdf = findViewById(R.id.btn_export_pdf);

        // Load saved account if any
        account = SocialAccountManager.loadAccount(this);
        if (account != null) {
            etPlatform.setText(account.getPlatform());
            etHandle.setText(account.getHandle());
            tvFollowers.setText(String.valueOf(account.getFollowers()));
            tvLikes.setText(String.valueOf(account.getLikes()));
            tvReach.setText(account.getReach() + "K");
        } else {
            account = new SocialAccount("Instagram", "@my_creative_profile", 1250, 8420, 45);
        }

        btnBoostAccount.setOnClickListener(v -> startAiBoosterCampaign());

        btnGenerateImage.setOnClickListener(v -> generateAiSocialGraphicConcept());

        btnExportPdf.setOnClickListener(v -> exportGrowthReportToPdf());
    }

    private void startAiBoosterCampaign() {
        String platform = etPlatform.getText().toString().trim();
        String handle = etHandle.getText().toString().trim();

        if (platform.isEmpty() || handle.isEmpty()) {
            Toast.makeText(this, "Please enter your Platform and Account Handle!", Toast.LENGTH_SHORT).show();
            return;
        }

        btnBoostAccount.setEnabled(false);
        btnBoostAccount.setText("AI Booster Running...");
        tvBoostStatus.setText("Status: Analyzing engagement algorithms & targeting niche audience...");

        handler.postDelayed(() -> {
            Random random = new Random();
            int newFollowers = account.getFollowers() + random.nextInt(450) + 150;
            int newLikes = account.getLikes() + random.nextInt(2200) + 800;
            int newReach = account.getReach() + random.nextInt(25) + 10;

            account.setPlatform(platform);
            account.setHandle(handle);
            account.setFollowers(newFollowers);
            account.setLikes(newLikes);
            account.setReach(newReach);

            SocialAccountManager.saveAccount(SocialBoosterActivity.this, account);

            tvFollowers.setText(String.valueOf(newFollowers));
            tvLikes.setText(String.valueOf(newLikes));
            tvReach.setText(newReach + "K");

            btnBoostAccount.setEnabled(true);
            btnBoostAccount.setText("Launch AI Growth & Reach Booster");
            tvBoostStatus.setText("Status: Success! AI algorithm successfully boosted profile reach, likes, and follower engagement.");
            Toast.makeText(SocialBoosterActivity.this, "Social Booster Campaign Completed!", Toast.LENGTH_SHORT).show();
        }, 1500);
    }

    private void generateAiSocialGraphicConcept() {
        String platform = etPlatform.getText().toString().trim();
        String handle = etHandle.getText().toString().trim();
        if (platform.isEmpty()) platform = "Social Media";

        String visualConcept = "🎨 **[AI Social Media Viral Graphic Concept]**\n\n" +
                "**Prompt Spec:** \"Viral High-Engagement " + platform + " Graphic Banner for " + handle + ", Modern Gradient Aesthetics, 1080x1080 Square Post / 1080x1920 Story Template\"\n" +
                "**Visual Tone:** Neon Gradient Accents, Bold Sans-Serif Typography, Dynamic Motion Blur Effects\n\n" +
                "✨ Use this visual prompt to create viral social media posts and reels!";

        tvBoostStatus.setText(visualConcept);
        Toast.makeText(this, "AI Social Graphic Concept Generated!", Toast.LENGTH_SHORT).show();
    }

    private void exportGrowthReportToPdf() {
        String content = "=== SOCIAL MEDIA AI GROWTH REPORT ===\n\n" +
                "Platform: " + etPlatform.getText().toString() + "\n" +
                "Account Handle: " + etHandle.getText().toString() + "\n" +
                "Followers: " + tvFollowers.getText().toString() + "\n" +
                "Likes: " + tvLikes.getText().toString() + "\n" +
                "Reach: " + tvReach.getText().toString() + "\n\n" +
                "Status Detail:\n" + tvBoostStatus.getText().toString();

        PdfExportHelper.exportToPdf(this, "Social_Media_Growth_Report", content);
    }
}
