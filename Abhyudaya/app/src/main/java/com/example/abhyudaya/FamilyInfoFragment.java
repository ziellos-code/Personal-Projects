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
 * Use the {@link FamilyInfoFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FamilyInfoFragment extends Fragment {

    private int studentId;
    private TextView txtFatherName;
    private TextView txtMotherName;
    private TextView txtFatherOccpn;
    private TextView txtMotherOccpn;
    private TextView txtFatherPhone;
    private TextView txtMotherPhone;
    private TextView txtNoOfSiblg;
    private TextView txtNoOfFamMembers;
    private Button btnEdit;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String STUDENT_ID = "studentId";

    public FamilyInfoFragment() {
        // Required empty public constructor
    }

     /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @return A new instance of fragment FamilyInfoFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static FamilyInfoFragment newInstance(int param1) {
        FamilyInfoFragment fragment = new FamilyInfoFragment();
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
            view = inflater.inflate(R.layout.fragment_family_info, null);
        else
            view = inflater.inflate(R.layout.fragment_family_info, container, false);

        initViews(view);
        //btnEdit.setOnClickListener(this);
        populateData();

        return view;
    }

    private void initViews(View view) {
        txtFatherName = view.findViewById(R.id.txtFatherName);
        txtMotherName = view.findViewById(R.id.txtMotherName);
        txtFatherOccpn = view.findViewById(R.id.txtFatherOccn);
        txtMotherOccpn = view.findViewById(R.id.txtMotherOccn);
        txtFatherPhone = view.findViewById(R.id.txtFatherPhone);
        txtMotherPhone = view.findViewById(R.id.txtMotherPhone);
        txtNoOfSiblg = view.findViewById(R.id.txtNoOfSibl);
        txtNoOfFamMembers = view.findViewById(R.id.txtNoOfFamMem);
    }

    private void populateData() {
        MyDBHelper dbHelper = new MyDBHelper(getActivity());
        FamilyInfo familyInfo = dbHelper.getFamilyInfo(studentId);

        txtFatherName.setText(familyInfo.getFatherName());
        txtMotherName.setText(familyInfo.getMotherName());
        txtFatherOccpn.setText(familyInfo.getFatherOccupation());
        txtMotherOccpn.setText(familyInfo.getMotherOccupation());
        txtFatherPhone.setText(familyInfo.getFatherPhone());
        txtMotherPhone.setText(familyInfo.getMotherPhone());
        txtNoOfSiblg.setText(String.valueOf(familyInfo.getNoOfSiblings()));
        txtNoOfFamMembers.setText(String.valueOf(familyInfo.getNoOfFamilyMembers()));

    }

    /*@Override
    public void onClick(View view) {
        Intent intent = new Intent(getActivity(), FamilyInfoActivity.class);
        intent.putExtra(FRAGMENT_STUDENT_ID, studentId);
        getActivity().startActivity(intent);
    }*/
}