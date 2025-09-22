package com.example.abhyudaya;

import static com.example.abhyudaya.PersonalInfoActivity.STUDENT_ID;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Bundle;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class SummaryActivity extends AppCompatActivity {

    public static final String FRAGMENT_STUDENT_ID = "fragment_student_id";
    private TabLayout tabLayout;
    private ViewPager2 viewPager;

    private int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        studentId = getIntent().getIntExtra(STUDENT_ID, -1);

        FragmentManager fm1 = getSupportFragmentManager();
        FragmentTransaction ft1 = fm1.beginTransaction();
        ft1.replace(R.id.framePersonalInfo, PersonalInfoFragment.newInstance(studentId));
        ft1.replace(R.id.frameFamilyInfo, FamilyInfoFragment.newInstance(studentId));
        ft1.replace(R.id.frameAdditionalInfo, AdditionalInfoFragment.newInstance(studentId));
        ft1.commit();

    }
}