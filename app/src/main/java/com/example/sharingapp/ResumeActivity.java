package com.example.sharingapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity for creating and optimizing ATS-friendly resumes for remote roles.
 * Includes AI Headshot Concept generation and PDF export.
 */
public class ResumeActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPhone, etTargetRole, etSkills, etExperience;
    private Button btnGenerateAts, btnGenerateImage, btnExportPdf;
    private TextView tvAtsResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume);

        etFullName = findViewById(R.id.et_full_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        etTargetRole = findViewById(R.id.et_target_role);
        etSkills = findViewById(R.id.et_skills);
        etExperience = findViewById(R.id.et_experience);
        btnGenerateAts = findViewById(R.id.btn_generate_ats);
        btnGenerateImage = findViewById(R.id.btn_generate_image);
        btnExportPdf = findViewById(R.id.btn_export_pdf);
        tvAtsResults = findViewById(R.id.tv_ats_results);

        // Load previously saved resume if any
        Resume savedResume = ResumeManager.loadResume(this);
        if (savedResume != null) {
            etFullName.setText(savedResume.getFullName());
            etEmail.setText(savedResume.getEmail());
            etPhone.setText(savedResume.getPhone());
            etTargetRole.setText(savedResume.getTargetRole());
            etSkills.setText(savedResume.getSkills());
            etExperience.setText(savedResume.getExperience());
        }

        btnGenerateAts.setOnClickListener(v -> generateAndOptimizeAts());

        btnGenerateImage.setOnClickListener(v -> generateAiHeadshotConcept());

        btnExportPdf.setOnClickListener(v -> exportResumeToPdf());
    }

    private void generateAndOptimizeAts() {
        String name = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String role = etTargetRole.getText().toString().trim();
        String skills = etSkills.getText().toString().trim();
        String experience = etExperience.getText().toString().trim();

        if (name.isEmpty() || role.isEmpty() || skills.isEmpty()) {
            Toast.makeText(this, "Please fill in Name, Target Role, and Skills!", Toast.LENGTH_SHORT).show();
            return;
        }

        Resume resume = new Resume(name, email, phone, role, skills, experience);
        ResumeManager.saveResume(this, resume);

        int atsScore = 70;
        if (email.contains("@")) atsScore += 10;
        if (!phone.isEmpty()) atsScore += 10;
        if (skills.length() > 20) atsScore += 10;

        StringBuilder feedback = new StringBuilder();
        feedback.append("=== ATS OPTIMIZATION REPORT ===\n\n");
        feedback.append("Candidate Name: ").append(name).append("\n");
        feedback.append("Target Role: ").append(role).append("\n");
        feedback.append("ATS Compatibility Score: ").append(atsScore).append("%\n\n");

        if (atsScore >= 90) {
            feedback.append("Status: EXCELLENT. Your resume is highly optimized for ATS parsers and remote job boards.\n");
        } else {
            feedback.append("Status: GOOD. Recommended improvements: Add quantifiable achievements in your experience section and include role-specific keywords.\n");
        }

        feedback.append("\n[Optimized Summary Preview]\n");
        feedback.append(name).append(" - ").append(role).append("\n");
        feedback.append("Core Competencies: ").append(skills).append("\n");
        feedback.append("Professional Experience: ").append(experience).append("\n");
        feedback.append("Contact: ").append(email).append(" | ").append(phone);

        tvAtsResults.setText(feedback.toString());
        Toast.makeText(this, "ATS Resume Generated & Optimized!", Toast.LENGTH_SHORT).show();
    }

    private void generateAiHeadshotConcept() {
        String name = etFullName.getText().toString().trim();
        String role = etTargetRole.getText().toString().trim();
        if (name.isEmpty()) name = "Candidate";
        if (role.isEmpty()) role = "Remote Professional";

        String visualConcept = "🎨 **[AI Professional Headshot Prompt Generated]**\n\n" +
                "**Prompt Spec:** \"Professional studio portrait headshot of " + name + ", " + role + ", formal business attire, neutral background, soft studio lighting, 8K resolution, DSLR photorealistic lens 85mm f/1.8\"\n" +
                "**Framing:** Eye-level professional profile headshot with natural lighting.\n\n" +
                "✨ Use this prompt in Midjourney, DALL-E 3, or Canva AI for your LinkedIn and Resume profile image!";

        tvAtsResults.setText(visualConcept);
        Toast.makeText(this, "AI Headshot Concept Generated!", Toast.LENGTH_SHORT).show();
    }

    private void exportResumeToPdf() {
        String content = tvAtsResults.getText().toString();
        PdfExportHelper.exportToPdf(this, "ATS_Resume_Document", content);
    }
}
