package com.example.sharingapp;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import java.util.List;

/**
 * Background WorkManager worker that fetches remote jobs and runs AI matching.
 */
public class JobSearchWorker extends Worker {

    public JobSearchWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        Context context = getApplicationContext();
        RemoteJobList jobList = new RemoteJobList();
        jobList.loadJobs(context);

        List<RemoteJob> apiJobs = RemoteJobList.fetchRemoteJobsFromApi();
        if (apiJobs.isEmpty()) {
            return Result.retry();
        }

        boolean newHighMatchFound = false;
        for (RemoteJob job : apiJobs) {
            JobAiMatcher.evaluateJob(job);
            if (!jobList.hasJob(job)) {
                jobList.addJob(job);
                if (job.getMatchScore() >= 75) {
                    newHighMatchFound = true;
                    JobNotificationHelper.showJobNotification(context, job);
                }
            }
        }

        jobList.saveJobs(context);
        return Result.success();
    }
}
