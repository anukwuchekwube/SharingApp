package com.example.sharingapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

/**
 * Adapter for displaying remote job postings in a ListView.
 */
public class RemoteJobAdapter extends ArrayAdapter<RemoteJob> {

    private final LayoutInflater inflater;

    public RemoteJobAdapter(Context context, ArrayList<RemoteJob> jobs) {
        super(context, 0, jobs);
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        RemoteJob job = getItem(position);

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_remote_job, parent, false);
        }

        TextView titleTv = convertView.findViewById(R.id.job_title_tv);
        TextView companyTv = convertView.findViewById(R.id.company_tv);
        TextView matchScoreTv = convertView.findViewById(R.id.match_score_tv);
        TextView aiSummaryTv = convertView.findViewById(R.id.ai_summary_tv);

        if (job != null) {
            titleTv.setText(job.getTitle());
            companyTv.setText(job.getCompanyName() + " • " + (job.getJobType() != null ? job.getJobType() : "Remote"));
            matchScoreTv.setText("AI Match Score: " + job.getMatchScore() + "%");
            aiSummaryTv.setText(job.getAiSummary());
        }

        return convertView;
    }
}
