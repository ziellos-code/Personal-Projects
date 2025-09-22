package com.example.abhyudaya;

import static com.example.abhyudaya.PersonalInfoFragment.ACTIVITY_NAME;
import static com.example.abhyudaya.SummaryActivity.FRAGMENT_STUDENT_ID;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class PersonalInfoActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edtStudentName, edtDateofBirth, edtGrade, edtPhoneNo;
    private EditText edtSchoolName, edtSchoolAddress1, edtSchoolAddress2, edtSchoolAddress3;
    private Button btnSave;

    public static final String STUDENT_ID = "student_id";
    private int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_info);

        Intent intent = getIntent();
        if (intent != null) {
            if (intent.getStringExtra(ACTIVITY_NAME) != null) {
                if (intent.getStringExtra(ACTIVITY_NAME).equals("SummaryActivity"))
                    Toast.makeText(this, "INSIDE IF - " + studentId, Toast.LENGTH_LONG)
                            .show();
                else
                    Toast.makeText(this, "INSIDE ELSE" + studentId, Toast.LENGTH_LONG)
                            .show();
            }
        }

        initViews();

        btnSave.setOnClickListener(this);
    }

    private void initViews() {
        edtStudentName = findViewById(R.id.edtStudentName);
        edtDateofBirth = findViewById(R.id.edtDateOfBirth);
        edtGrade = findViewById(R.id.edtGrade);
        edtPhoneNo = findViewById(R.id.edtPhoneNo);
        edtSchoolName = findViewById(R.id.edtSchoolName);
        edtSchoolAddress1 = findViewById(R.id.edtSchoolAddress1);
        edtSchoolAddress2 = findViewById(R.id.edtSchoolAddress3);
        edtSchoolAddress3 = findViewById(R.id.edtSchoolAddress3);
        btnSave = findViewById(R.id.btnSave);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSave:
                saveData();
                Intent intent = new Intent(PersonalInfoActivity.this, FamilyInfoActivity.class);
                intent.putExtra(STUDENT_ID, studentId);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                break;
            default:
                break;
        }
    }

    private void saveData() {
        String studentName = edtStudentName.getText().toString();
        String dateOfBirth = edtDateofBirth.getText().toString();
        String grade = edtGrade.getText().toString();
        String phoneNo = edtPhoneNo.getText().toString();
        String schoolName = edtSchoolName.getText().toString();
        String schoolAddress1 = edtSchoolAddress1.getText().toString();
        String schoolAddress2 = edtSchoolAddress2.getText().toString();
        String schoolAddress3 = edtSchoolAddress3.getText().toString();

        PersonalInfo personalInfo = new PersonalInfo(studentName, dateOfBirth,
                grade, phoneNo, schoolName, schoolAddress1, schoolAddress2,
                schoolAddress3);

        MyDBHelper dbHelper = new MyDBHelper(this);
        studentId = dbHelper.addPersonalInfo(personalInfo);
    }
}