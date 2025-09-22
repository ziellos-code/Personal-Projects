package com.example.abhyudaya;

import static com.example.abhyudaya.PersonalInfoActivity.STUDENT_ID;
import static com.example.abhyudaya.SummaryActivity.FRAGMENT_STUDENT_ID;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class AdditionalInfoActivity extends AppCompatActivity implements View.OnClickListener {

    private static final String STUDENT_ID = "student_id";
    private EditText edtFatherIncome, edtMotherIncome, edtHomeAddress1;
    private EditText edtHomeAddress2, edtHomeAddress3;
    private EditText edtSchoolAnnualFee, edtScholarshipAvailedDate;
    private Button btnSave;

    private int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_additional_info);

        Intent intent =getIntent();
        if (intent != null) {
            if (intent.hasExtra(STUDENT_ID))
                studentId = intent.getIntExtra(STUDENT_ID, -1);
            if (intent.hasExtra(FRAGMENT_STUDENT_ID))
                studentId = intent.getIntExtra(FRAGMENT_STUDENT_ID, -1);
        }

        initViews();

        btnSave.setOnClickListener(this);
    }

    private void initViews() {
        edtFatherIncome = findViewById(R.id.edtFatherIncome);
        edtMotherIncome = findViewById(R.id.edtMotherIncome);
        edtHomeAddress1 = findViewById(R.id.edtHomeAddress1);
        edtHomeAddress2 = findViewById(R.id.edtHomeAddress2);
        edtHomeAddress3 = findViewById(R.id.edtHomeAddress3);
        edtSchoolAnnualFee = findViewById(R.id.edtSchoolAnnualFee);
        edtScholarshipAvailedDate = findViewById(R.id.edtScholarshipAvailDate);
        btnSave = findViewById(R.id.btnSave);

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSave:
                saveData();
                Intent intent = new Intent(AdditionalInfoActivity.this,
                        SummaryActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra(STUDENT_ID, studentId);
                startActivity(intent);

                break;
            default:
                break;
        }
    }

    private void saveData() {
        int fatherIncome = Integer.parseInt(edtFatherIncome.getText().toString());
        int motherIncome = Integer.parseInt(edtMotherIncome.getText().toString());
        String homeAddress1 = edtHomeAddress1.getText().toString();
        String homeAddress2 = edtHomeAddress2.getText().toString();
        String homeAddress3 = edtHomeAddress3.getText().toString();
        int schoolAnnualFee = Integer.parseInt(edtSchoolAnnualFee.getText().toString());
        String scholarshipAvailedDate = edtScholarshipAvailedDate.getText().toString();

        AdditionalInfo additionalInfo = new AdditionalInfo(fatherIncome, motherIncome,
                homeAddress1, homeAddress2, homeAddress3, schoolAnnualFee, scholarshipAvailedDate, studentId);

        MyDBHelper dbHelper = new MyDBHelper(this);
        dbHelper.addAdditionalInfo(additionalInfo);
    }
}