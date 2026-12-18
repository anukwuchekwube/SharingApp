package com.example.sharingapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Environment;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Helper utility to export text reports and AI outputs into PDF files.
 */
public class PdfExportHelper {

    public static void exportToPdf(Context context, String title, String content) {
        if (content == null || content.trim().isEmpty()) {
            Toast.makeText(context, "No content available to export", Toast.LENGTH_SHORT).show();
            return;
        }

        PdfDocument document = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
        PdfDocument.Page page = document.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        Paint titlePaint = new Paint();
        titlePaint.setColor(Color.BLACK);
        titlePaint.setTextSize(16f);
        titlePaint.setFakeBoldText(true);

        Paint textPaint = new Paint();
        textPaint.setColor(Color.DKGRAY);
        textPaint.setTextSize(11f);

        canvas.drawText(title, 36, 45, titlePaint);

        String[] lines = content.split("\n");
        int y = 75;
        for (String line : lines) {
            String cleanLine = line.replaceAll("\\*", ""); // Clean markdown symbols for PDF view
            if (cleanLine.length() > 70) {
                int mid = Math.min(70, cleanLine.length());
                canvas.drawText(cleanLine.substring(0, mid), 36, y, textPaint);
                y += 16;
                canvas.drawText(cleanLine.substring(mid), 36, y, textPaint);
            } else {
                canvas.drawText(cleanLine, 36, y, textPaint);
            }
            y += 16;
            if (y > 800) {
                break;
            }
        }

        document.finishPage(page);

        try {
            File pdfDir = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "AI_Reports");
            if (!pdfDir.exists()) {
                pdfDir.mkdirs();
            }
            String fileName = title.replaceAll("[^a-zA-Z0-9]", "_") + "_" + System.currentTimeMillis() + ".pdf";
            File pdfFile = new File(pdfDir, fileName);

            FileOutputStream fos = new FileOutputStream(pdfFile);
            document.writeTo(fos);
            document.close();
            fos.close();

            Toast.makeText(context, "PDF Exported Successfully: " + pdfFile.getName(), Toast.LENGTH_LONG).show();

            try {
                Uri pdfUri = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", pdfFile);
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setDataAndType(pdfUri, "application/pdf");
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(Intent.createChooser(intent, "Open PDF Report"));
            } catch (Exception e) {
                // Uri intent handling fallback
            }

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(context, "Failed to write PDF: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
