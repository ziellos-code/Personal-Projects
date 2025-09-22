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

public class FamilyInfoActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edtFatherName, edtMotherName, edtFatherOccupation;
    private EditText edtMotherOccupation, edtFatherPhone, edtMotherPhone;
    private EditText edtNoOfSiblings, edtNoOfFamMembers;
    private Button btnSave;

    private int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family_info);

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
        edtFatherName = findViewById(R.id.edtFatherName);
        edtMotherName = findViewById(R.id.edtMotherName);
        edtFatherOccupation = findViewById(R.id.edtFatherOccupation);
        edtMotherOccupation = findViewById(R.id.edtMotherOccupation);
        edtFatherPhone = findViewById(R.id.edtFatherPhone);
        edtMotherPhone = findViewById(R.id.edtMotherPhone);
        edtNoOfSiblings = findViewById(R.id.edtNoOfSiblings);
        edtNoOfFamMembers = findViewById(R.id.edtNoOfFamMembers);
        btnSave = findViewById(R.id.btnSave);

    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnSave:
                saveData();
                Intent intent = new Intent(FamilyInfoActivity.this, AdditionalInfoActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra(STUDENT_ID, studentId);
                startActivity(intent);
                break;
            default:
                break;
        }
    }

    private void saveData() {
        String fatherName = edtFatherName.getText().toString();
        String motherName = edtMotherName.getText().toString();
        String fatherOccupation = edtFatherOccupation.getText().toString();
        String motherOccupation = edtMotherOccupation.getText().toString();
        String fatherPhone = edtFatherPhone.getText().toString();
        String motherPhone = edtMotherPhone.getText().toString();
        int noOfSiblings = Integer.parseInt(edtNoOfSiblings.getText().toString());
        int noOfFamMembers = Integer.parseInt(edtNoOfFamMembers.getText().toString());

        FamilyInfo familyInfo = new FamilyInfo(fatherName, motherName, fatherOccupation,
                motherOccupation, fatherPhone, motherPhone, noOfSiblings, noOfFamMembers, studentId);

        MyDBHelper dbHelper = new MyDBHelper(this);
        dbHelper.addFamilyInfo(familyInfo);
    }
}