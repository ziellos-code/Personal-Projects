package com.example.abhyudaya;

import static com.example.abhyudaya.SummaryActivity.FRAGMENT_STUDENT_ID;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AdditionalInfoFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AdditionalInfoFragment extends Fragment {

    //TODO: change String type to Date type where ever appropriate
    //TODO: add validations everywhere
    private int studentId;

    private TextView txtFatherIncome;
    private TextView txtMotherIncome;
    private TextView txtSchoolFee;
    private TextView txtScholarshipDate;
    private TextView txtHomeAddress1;
    private TextView txtHomeAddress2;
    private TextView txtHomeAddress3;
    private Button btnEdit;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String STUDENT_ID = "studentId";

    public AdditionalInfoFragment() {
        // Required empty public constructor
    }

     /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @return A new instance of fragment AdditionalInfoFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static AdditionalInfoFragment newInstance(int param1) {
        AdditionalInfoFragment fragment = new AdditionalInfoFragment();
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
        if (container == null)
            view = inflater.inflate(R.layout.fragment_additional_info, null);
        else
            view = inflater.inflate(R.layout.fragment_additional_info, container, false);

        initViews(view);

        // btnEdit.setOnClickListener(this);
        populateData();

        return view;
    }

    private void initViews(View view) {
        txtFatherIncome = view.findViewById(R.id.txtFatherIncome);
        txtMotherIncome = view.findViewById(R.id.txtMotherIncome);
        txtSchoolFee = view.findViewById(R.id.txtSchoolFee);
        txtScholarshipDate = view.findViewById(R.id.txtScholarshipDate);
        txtHomeAddress1 = view.findViewById(R.id.txtHomeAddress1);
        txtHomeAddress2 = view.findViewById(R.id.txtHomeAddress2);
        txtHomeAddress3 = view.findViewById(R.id.txtHomeAddress3);
        btnEdit = view.findViewById(R.id.btnEdit);
    }

    private void populateData() {
        MyDBHelper dbHelper = new MyDBHelper(getActivity());
        AdditionalInfo additionalInfo = dbHelper.getAdditionalInfo(studentId);

        txtFatherIncome.setText(String.valueOf(additionalInfo.getFatherIncome()));
        txtMotherIncome.setText(String.valueOf(additionalInfo.getMotherIncome()));
        txtSchoolFee.setText(String.valueOf(additionalInfo.getSchoolAnnualFee()));
        txtScholarshipDate.setText(additionalInfo.getScholarshipAvailedDate());
        txtHomeAddress1.setText(additionalInfo.getHomeAddress1());
        txtHomeAddress2.setText(additionalInfo.getHomeAddress2());
        txtHomeAddress3.setText(additionalInfo.getHomeAddress3());

    }

    //@Override
    /*public void onClick(View view) {
        Intent intent = new Intent(getActivity(), FamilyInfoActivity.class);
        intent.putExtra(FRAGMENT_STUDENT_ID, studentId);
        getActivity().startActivity(intent);
    }*/
}