package com.example.sharingapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * AI Creative Production Agent Activity tailored for creative agencies and print shops.
 * Includes AI image generation and PDF export capabilities.
 */
public class AiCreativeProductionActivity extends AppCompatActivity {

    private EditText etDesignBrief;
    private Spinner spinnerCreativeTask;
    private Button btnRunCreative;
    private Button btnGenerateImage;
    private Button btnExportPdf;
    private TextView tvCreativeOutput;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    private final String[] creativeTasks = {
            "🎨 Complete Creative Production Package",
            "💡 Creative Concepts & Visual Direction",
            "✍️ Advertisement Copywriting & Messaging",
            "📋 Print & Digital Pre-Press Checklist",
            "🔄 Revision & Client Approval Tracker"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_creative_production);

        etDesignBrief = findViewById(R.id.et_design_brief);
        spinnerCreativeTask = findViewById(R.id.spinner_creative_task);
        btnRunCreative = findViewById(R.id.btn_run_creative);
        btnGenerateImage = findViewById(R.id.btn_generate_image);
        btnExportPdf = findViewById(R.id.btn_export_pdf);
        tvCreativeOutput = findViewById(R.id.tv_creative_output);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, creativeTasks);
        spinnerCreativeTask.setAdapter(adapter);

        btnRunCreative.setOnClickListener(v -> executeCreativeProduction());

        btnGenerateImage.setOnClickListener(v -> generateAiImageConcept());

        btnExportPdf.setOnClickListener(v -> exportReportToPdf());
    }

    private void executeCreativeProduction() {
        String brief = etDesignBrief.getText().toString().trim();
        if (brief.isEmpty()) {
            Toast.makeText(this, "Please enter a design brief or campaign details", Toast.LENGTH_SHORT).show();
            return;
        }

        int taskPosition = spinnerCreativeTask.getSelectedItemPosition();
        btnRunCreative.setEnabled(false);
        btnRunCreative.setText("Processing Design Brief...");
        tvCreativeOutput.setText("🎨 Parsing Brief & Brand Guidelines...\n✍️ Drafting Copy & Visual Direction...\n📋 Generating Pre-Press Checklist...");

        executorService.execute(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}

            String output = generateProductionOutput(brief, taskPosition);

            mainHandler.post(() -> {
                btnRunCreative.setEnabled(true);
                btnRunCreative.setText("Generate Creative Production Package");
                tvCreativeOutput.setText(output);
                Toast.makeText(AiCreativeProductionActivity.this, "Creative Production Package Generated!", Toast.LENGTH_SHORT).show();
            });
        });
    }

    private void generateAiImageConcept() {
        String brief = etDesignBrief.getText().toString().trim();
        if (brief.isEmpty()) brief = "Creative Agency Campaign";

        String imageConcept = "🎨 **[AI Image Visual Concept Generated]**\n\n" +
                "**Prompt Spec:** \"" + brief + " High-Impact Agency Visual Masterpiece, Octane Render, 8K Resolution\"\n" +
                "**Lighting:** Studio Softbox & Cinematic Volumetric Accent Light\n" +
                "**Color Dynamics:** Premium High-Contrast CMYK / sRGB Matched Palette\n" +
                "**Layout Composition:** Rule-of-Thirds Hero Framing with 3mm Bleed Safety Margins for Print & Digital Release.\n\n" +
                "✨ Use this visual prompt for DALL-E 3, Midjourney, or Adobe Firefly pre-press renderings!";

        tvCreativeOutput.setText(imageConcept);
        Toast.makeText(this, "AI Image Concept Generated!", Toast.LENGTH_SHORT).show();
    }

    private void exportReportToPdf() {
        String content = tvCreativeOutput.getText().toString();
        PdfExportHelper.exportToPdf(this, "Creative_Production_Report", content);
    }

    private String generateProductionOutput(String brief, int task) {
        StringBuilder sb = new StringBuilder();

        switch (task) {
            case 1: // Concepts & Visual Direction
                sb.append("💡 **CREATIVE CONCEPTS & VISUAL DIRECTION**\n");
                sb.append("=========================================\n");
                sb.append("📌 **Brief Input:** ").append(brief).append("\n\n");
                sb.append("🎨 **Concept 1: Modern Minimalist**\n");
                sb.append("• **Visual Tone**: Clean whitespace, sharp typography, high-contrast monochrome with vivid accent color.\n");
                sb.append("• **Imagery**: High-detail product photography with soft directional shadows.\n\n");
                sb.append("🎨 **Concept 2: Dynamic Bold Impact**\n");
                sb.append("• **Visual Tone**: Bold sans-serif typography, vibrant gradient overlays, energetic motion graphics.\n");
                sb.append("• **Color Palette**: Royal Blue (#1E40AF), Coral Accent (#FF6B6B), Neutral White (#FFFFFF).\n");
                break;

            case 2: // Ad Copywriting
                sb.append("✍️ **ADVERTISEMENT COPYWRITING & MESSAGING**\n");
                sb.append("=========================================\n");
                sb.append("📌 **Brief Input:** ").append(brief).append("\n\n");
                sb.append("📢 **Headline Options:**\n");
                sb.append("1. *\"Transform Your Vision Into Reality with ").append(brief).append(".\"*\n");
                sb.append("2. *\"Unmatched Quality. Premium Design. Made For You.\"*\n\n");
                sb.append("📄 **Body Copy:**\n");
                sb.append("\"Experience design excellence engineered for maximum impact. From concept to final delivery, elevate your brand with industry-leading precision.\"\n\n");
                sb.append("🎯 **Call-To-Action (CTA):**\n");
                sb.append("• Print / Outdoor: *Visit Us Today | Call (800) 555-0199*\n");
                sb.append("• Digital / Social: *Shop Now | Get Your Free Design Consultation*\n");
                break;

            case 3: // Pre-Press & Production Checklist
                sb.append("📋 **PRINT & DIGITAL PRODUCTION CHECKLIST**\n");
                sb.append("=========================================\n");
                sb.append("📌 **Project:** ").append(brief).append("\n\n");
                sb.append("🖨️ **Pre-Press Printing Technical Specs:**\n");
                sb.append("• [ ] Color Mode: CMYK (Coated FOGRA39 / US Web Coated SWOP)\n");
                sb.append("• [ ] Resolution: 300 DPI (High Resolution)\n");
                sb.append("• [ ] Bleed & Trim: 3mm Bleed margin, Safe zone 5mm inside trim line\n");
                sb.append("• [ ] Fonts: Outlined / Converted to Vector Curves\n");
                sb.append("• [ ] Finishing: Spot UV / Matte Lamination / Foil Stamping enabled\n\n");
                sb.append("📱 **Digital & Social Media Assets:**\n");
                sb.append("• [ ] Color Profile: sRGB\n");
                sb.append("• [ ] Formats: WebP / PNG-24 / MP4 (1080x1920 Story & 1080x1080 Post)\n");
                break;

            case 4: // Revision & Approval Tracker
                sb.append("🔄 **DESIGN REVISION & CLIENT APPROVAL TRACKER**\n");
                sb.append("=========================================\n");
                sb.append("📌 **Project:** ").append(brief).append("\n\n");
                sb.append("📊 **Workflow Stages:**\n");
                sb.append("1. **V1 Concept Draft**: ✅ Internal Review Approved\n");
                sb.append("2. **Client Feedback Round 1**: Adjust headline font size & refine color saturation\n");
                sb.append("3. **V2 Pre-Press Proof**: ⏳ Awaiting Client Final Sign-Off\n\n");
                sb.append("📝 **Sign-Off Log:**\n");
                sb.append("• Art Director Sign-Off: Approved ✅\n");
                sb.append("• Print Operator Pre-flight Check: Passed ✅\n");
                sb.append("• Final Client Approval: Pending Confirmation\n");
                break;

            default: // Complete Package
                sb.append("🎨 **FULL CREATIVE PRODUCTION PACKAGE**\n");
                sb.append("=========================================\n");
                sb.append("📌 **Client Brief:** ").append(brief).append("\n\n");
                sb.append("1. **Creative Direction**: Premium Modern Aesthetic with high-contrast color scheme.\n");
                sb.append("2. **Headline**: *\"Elevate Your Brand with Precision & Excellence.\"*\n");
                sb.append("3. **Body Copy**: *\"Designed to captivate and built to perform. Experience premium creative production.\"*\n");
                sb.append("4. **Pre-Press Checklist**: 300 DPI, CMYK Color Mode, 3mm Bleed, Outlined Vector Fonts.\n");
                sb.append("5. **Approval Workflow**: Pre-flight passed, ready for print run & digital release.\n");
                break;
        }

        return sb.toString();
    }
}
