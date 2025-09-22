package com.example.abhyudaya;

import static com.example.abhyudaya.SummaryActivity.FRAGMENT_STUDENT_ID;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import java.io.Serializable;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link PersonalInfoFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class PersonalInfoFragment extends Fragment implements View.OnClickListener,
        Parcelable {

    private int studentId;
    private TextView txtStudentName;
    private TextView txtDOB;
    private TextView txtGrade;
    private TextView txtPhoneNo;
    private TextView txtSchoolName;
    private TextView txtSchoolAddress1;
    private TextView txtSchoolAddress2;
    private TextView txtSchoolAddress3;
    private Button btnEdit;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String STUDENT_ID = "studentId";
    public static final String ACTIVITY_NAME = "activity_name";
    public static final String PERSONAL_INFO_OBJ = "personal_info_object";
    private PersonalInfo personalInfo;

    public PersonalInfoFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @return A new instance of fragment PersonalInfoFragment.
     */
    // TODO: Rename and change types and number of parameters

    public static PersonalInfoFragment newInstance(int param1) {
        PersonalInfoFragment fragment = new PersonalInfoFragment();
        Bundle args = new Bundle();
        args.putInt(STUDENT_ID, param1);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.studentId = getArguments().getInt(STUDENT_ID);
       }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view;
        if (container== null)
            view =  inflater.inflate(R.layout.fragment_personal_info, null);
        else
            view =  inflater.inflate(R.layout.fragment_personal_info, container, false);

        initViews(view);
        populateData();
        btnEdit.setOnClickListener(this);
        return view;
    }

    private void initViews(View view) {
        txtStudentName = view.findViewById(R.id.txtStudentName);
        txtDOB = view.findViewById(R.id.txtDOB);
        txtGrade = view.findViewById(R.id.txtGrade);
        txtPhoneNo = view.findViewById(R.id.txtPhoneNo);
        txtSchoolName= view.findViewById(R.id.txtSchoolName);
        txtSchoolAddress1= view.findViewById(R.id.txtSchoolAddress1);
        txtSchoolAddress2= view.findViewById(R.id.txtSchoolAddress2);
        txtSchoolAddress3= view.findViewById(R.id.txtSchoolAddress3);
        btnEdit = view.findViewById(R.id.btnEdit);
    }

    private void populateData() {
        MyDBHelper dbHelper = new MyDBHelper(getActivity());
        personalInfo = dbHelper.getPersonalInfo(studentId);

        txtStudentName.setText(personalInfo.getStudentName());
        txtDOB.setText(personalInfo.getDateOfBirth());
        txtGrade.setText(personalInfo.getGrade());
        txtPhoneNo.setText(personalInfo.getPhoneNo());
        txtSchoolName.setText(personalInfo.getSchoolName());
        txtSchoolAddress1.setText(personalInfo.getSchoolAddress1());
        txtSchoolAddress2.setText(personalInfo.getSchoolAddress2());
        txtSchoolAddress3.setText(personalInfo.getSchoolAddress3());
    }

    @Override
    public void onClick(View view) {
        Intent intent = new Intent(getActivity(), PersonalInfoActivity.class);
        intent.putExtra(ACTIVITY_NAME, getActivity().getClass().getSimpleName());
        intent.putExtra(PERSONAL_INFO_OBJ, personalInfo);
        getActivity().startActivity(intent);

    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.
    }
}