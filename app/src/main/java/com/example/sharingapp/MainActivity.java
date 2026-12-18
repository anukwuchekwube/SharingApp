package com.example.sharingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

/**
 * Home Activity of the App
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        SectionsPagerAdapter mSectionsPagerAdapter = new SectionsPagerAdapter(getSupportFragmentManager());

        ViewPager mViewPager = findViewById(R.id.container);
        mViewPager.setAdapter(mSectionsPagerAdapter);
        mViewPager.setOffscreenPageLimit(0);

        TabLayout tabLayout = findViewById(R.id.tabs);
        tabLayout.setupWithViewPager(mViewPager);
    }

    public void addItemActivity(View view) {
        Intent intent = new Intent(this, AddItemActivity.class);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.contacts) {
            Intent intent = new Intent(this, ContactsActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.remote_jobs) {
            Intent intent = new Intent(this, RemoteJobsActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.ats_resume) {
            Intent intent = new Intent(this, ResumeActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.social_booster) {
            Intent intent = new Intent(this, SocialBoosterActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.ai_creative) {
            Intent intent = new Intent(this, AiCreativeProductionActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.ai_research) {
            Intent intent = new Intent(this, AiResearchActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.web_version) {
            Intent intent = new Intent(this, WebActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
