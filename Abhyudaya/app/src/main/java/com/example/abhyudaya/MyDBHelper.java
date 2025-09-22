package com.example.abhyudaya;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class MyDBHelper extends SQLiteOpenHelper {
    private static final String TAG = "MyDBHelper";

    //TODO: put the static fields in a separate util file
    // database details
    private static final String DATABASE_NAME = "AbhyudayaDB";
    private static final int DATABASE_VERSION = 5;

    // user profile table (to login to the app)
    private static final String TABLE_USER_INFO = "user_info";
    private static final String USER_ID = "user_id";
    private static final String USER_NAME = "user_name";
    private static final String PASSWORD = "password";

    // personal information table
    private static final String TABLE_PERSONAL_INFO = "personal_info";
    private static final String STUDENT_ID = "student_id";
    private static final String STUDENT_NAME = "student_name";
    private static final String DATE_OF_BIRTH = "date_of_birth";
    private static final String GRADE = "grade";
    private static final String PHONE_NUMBER = "phone_number";
    private static final String SCHOOL_NAME = "school_name";
    private static final String SCHOOL_ADDRESS1 = "school_address1";
    private static final String SCHOOL_ADDRESS2 = "school_address2";
    private static final String SCHOOL_ADDRESS3 = "school_address3";

    // family information table
    private static final String TABLE_FAMILY_INFO = "family_info";
    private static final String FAMILY_ID = "family_id";
    private static final String FATHER_NAME = "father_name";
    private static final String MOTHER_NAME = "mother_name";
    private static final String FATHER_OCCUPATION = "father_occupation";
    private static final String MOTHER_OCCUPATION = "mother_occupation";
    private static final String FATHER_PHONE = "father_phone";
    private static final String MOTHER_PHONE = "mother_phone";
    private static final String NO_OF_SIBLINGS = "no_of_siblings";
    private static final String NO_OF_FAMILY_MEMBERS = "no_of_family_members";

    // Additional information table
    private static final String TABLE_ADDITIONAL_INFO = "additional_info";
    private static final String ADDITIONAL_INFO_ID = "additional_info_id";
    private static final String FATHER_INCOME = "father_income";
    private static final String MOTHER_INCOME = "mother_income";
    private static final String HOME_ADDRESS1 = "home_address1";
    private static final String HOME_ADDRESS2 = "home_address2";
    private static final String HOME_ADDRESS3 = "home_address3";
    private static final String SCHOOL_ANNUAL_FEE = "school_annual_fee";
    private static final String SCHOLARSHIP_AVAILED_DATE = "scholarship_availed_date";

    SQLiteDatabase database;

    public MyDBHelper(Context context) {
          super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {

        // create User Info table
        String strUserInfo = "CREATE TABLE " + TABLE_USER_INFO + " (" +
                USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                USER_NAME + " TEXT, " +
                PASSWORD + " TEXT);";
        sqLiteDatabase.execSQL(strUserInfo);

        // create Personal Info table
        String strPersonalInfo = "CREATE TABLE " + TABLE_PERSONAL_INFO + " (" +
                STUDENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                STUDENT_NAME + " TEXT, " +
                DATE_OF_BIRTH + " TEXT, " +
                GRADE + " TEXT, " +
                PHONE_NUMBER + " TEXT, " +
                SCHOOL_NAME + " TEXT, " +
                SCHOOL_ADDRESS1 + " TEXT, " +
                SCHOOL_ADDRESS2 + " TEXT, " +
                SCHOOL_ADDRESS3 + " TEXT);";
        sqLiteDatabase.execSQL(strPersonalInfo);

        // create Family Info table
        String strFamilyInfo = "CREATE TABLE " + TABLE_FAMILY_INFO + " (" +
                FAMILY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FATHER_NAME + " TEXT, " +
                MOTHER_NAME + " TEXT, " +
                FATHER_OCCUPATION + " TEXT, " +
                MOTHER_OCCUPATION + " TEXT, " +
                FATHER_PHONE + " TEXT, " +
                MOTHER_PHONE + " TEXT, " +
                NO_OF_SIBLINGS + " INTEGER, " +
                NO_OF_FAMILY_MEMBERS + " INTEGER, " +
                STUDENT_ID + " INTEGER);";
        sqLiteDatabase.execSQL(strFamilyInfo);

        // create Additional Info table
        String strAdditionalInfo = "CREATE TABLE " + TABLE_ADDITIONAL_INFO + " (" +
                ADDITIONAL_INFO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                FATHER_INCOME + " INTEGER, " +
                MOTHER_INCOME + " INTEGER, " +
                HOME_ADDRESS1 + " TEXT, " +
                HOME_ADDRESS2 + " TEXT, " +
                HOME_ADDRESS3 + " TEXT, " +
                SCHOOL_ANNUAL_FEE + " INTEGER, " +
                SCHOLARSHIP_AVAILED_DATE + " TEXT, " +
                STUDENT_ID + " INTEGER);";
        sqLiteDatabase.execSQL(strAdditionalInfo);

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_INFO);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_PERSONAL_INFO);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_FAMILY_INFO);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_ADDITIONAL_INFO);
        onCreate(sqLiteDatabase);
    }

    // inserting records into TABLE_PERSONAL_INFO
    public int addPersonalInfo(PersonalInfo personalInfo) {
        int studentId = 0;
        ContentValues values = new ContentValues();
        values.put(STUDENT_NAME, personalInfo.getStudentName());
        values.put(DATE_OF_BIRTH, personalInfo.getDateOfBirth());
        values.put(GRADE, personalInfo.getGrade());
        values.put(PHONE_NUMBER, personalInfo.getPhoneNo());
        values.put(SCHOOL_NAME, personalInfo.getSchoolName());
        values.put(SCHOOL_ADDRESS1, personalInfo.getSchoolAddress1());
        values.put(SCHOOL_ADDRESS2, personalInfo.getSchoolAddress2());
        values.put(SCHOOL_ADDRESS3, personalInfo.getSchoolAddress3());

        database = getWritableDatabase();
        database.insert(TABLE_PERSONAL_INFO, null, values);
        Cursor cursor = database.rawQuery("SELECT last_insert_rowid();", null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                studentId = cursor.getInt(0);
            }
            cursor.close();
            database.close();
        }
        return studentId;
    }

    // inserting records into TABLE_FAMILY_INFO
    public void addFamilyInfo(FamilyInfo familyInfo) {
        ContentValues values = new ContentValues();
        values.put(FATHER_NAME, familyInfo.getFatherName());
        values.put(MOTHER_NAME, familyInfo.getMotherName());
        values.put(FATHER_OCCUPATION, familyInfo.getFatherOccupation());
        values.put(MOTHER_OCCUPATION, familyInfo.getMotherOccupation());
        values.put(FATHER_PHONE, familyInfo.getFatherPhone());
        values.put(MOTHER_PHONE, familyInfo.getMotherPhone());
        values.put(NO_OF_SIBLINGS, familyInfo.getNoOfSiblings());
        values.put(NO_OF_FAMILY_MEMBERS, familyInfo.getNoOfFamilyMembers());
        values.put(STUDENT_ID, familyInfo.getStudentId());

        database = getWritableDatabase();
        database.insert(TABLE_FAMILY_INFO, null, values);
        database.close();
    }

    // inserting records into TABLE_ADDITIONAL_INFO
    public void addAdditionalInfo (AdditionalInfo additionalInfo) {
        ContentValues values = new ContentValues();
        values.put(FATHER_INCOME, additionalInfo.getFatherIncome());
        values.put(MOTHER_INCOME, additionalInfo.getMotherIncome());
        values.put(HOME_ADDRESS1, additionalInfo.getHomeAddress1());
        values.put(HOME_ADDRESS2, additionalInfo.getHomeAddress2());
        values.put(HOME_ADDRESS3, additionalInfo.getHomeAddress3());
        values.put(SCHOOL_ANNUAL_FEE, additionalInfo.getSchoolAnnualFee());
        values.put(SCHOLARSHIP_AVAILED_DATE, additionalInfo.getScholarshipAvailedDate());
        values.put(STUDENT_ID, additionalInfo.getStudentId());

        database = getWritableDatabase();
        database.insert(TABLE_ADDITIONAL_INFO, null, values);
        database.close();
    }

    // verify username and password of the user during Login
    public boolean verifyUserCredentials(String userName, String password) {
        boolean userProfileFound = false;
        SQLiteDatabase database = getReadableDatabase();
        Cursor cursor = database.query(TABLE_USER_INFO, new String[]{USER_NAME, PASSWORD},
                null, null, null, null, null, null);
        if (cursor!= null) {
            if (cursor.moveToNext()) {
                for (int i = 0; i < cursor.getCount(); i++){
                    //TODO: replace numbers with column count constants
                    if (cursor.getString(0).equals(userName)){
                        if (cursor.getString(1).equals(password)) {
                            userProfileFound = true;
                            break;
                        }
                    }
                    cursor.moveToNext();
                }
            }
            cursor.close();
        }
        database.close();
        return userProfileFound;
    }

    public PersonalInfo getPersonalInfo(int studentId) {
        SQLiteDatabase database = getReadableDatabase();
        // Cursor cursor = database.query(TABLE_PERSONAL_INFO, null,
           //     PHONE_NUMBER + "= " + phoneNum,
             //   null, null, null, null);
        //TODO: change rawQuery to Query
        String str = "SELECT * FROM " + TABLE_PERSONAL_INFO +
                " WHERE " + STUDENT_ID + " = " + studentId + ";";
        Cursor cursor = database.rawQuery(str, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                PersonalInfo personalInfo = new PersonalInfo(cursor.getInt(0),
                        cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4),
                        cursor.getString(5), cursor.getString(6),
                        cursor.getString(7), cursor.getString(8));
                cursor.close();
                database.close();
                return personalInfo;
            }
            cursor.close();
        }
        database.close();

        return null;
    }

    public FamilyInfo getFamilyInfo(int studentId) {
        SQLiteDatabase database = getReadableDatabase();
        // Cursor cursor = database.query(TABLE_PERSONAL_INFO, null,
        //     PHONE_NUMBER + "= " + phoneNum,
        //   null, null, null, null);
        //TODO: change rawQuery to Query
        //TODO: remove hardcoding of column counts
        String str = "SELECT * FROM " + TABLE_FAMILY_INFO +
                " WHERE " + STUDENT_ID + " = " + studentId + ";";
        Cursor cursor = database.rawQuery(str, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                FamilyInfo familyInfo = new FamilyInfo(cursor.getInt(0),
                        cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4),
                        cursor.getString(5), cursor.getString(6),
                        cursor.getInt(7), cursor.getInt(8), cursor.getInt(9));
                cursor.close();
                database.close();
                return familyInfo;
            }
            cursor.close();
        }
        database.close();

        return null;
    }

    public AdditionalInfo getAdditionalInfo(int studentId) {
        SQLiteDatabase database = getReadableDatabase();
        // Cursor cursor = database.query(TABLE_PERSONAL_INFO, null,
        //     PHONE_NUMBER + "= " + phoneNum,
        //   null, null, null, null);
        //TODO: change rawQuery to Query
        //TODO: remove hardcoding of column counts
        String str = "SELECT * FROM " + TABLE_ADDITIONAL_INFO +
                " WHERE " + STUDENT_ID + " = " + studentId + ";";
        Cursor cursor = database.rawQuery(str, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                AdditionalInfo additionalInfo = new AdditionalInfo(cursor.getInt(0),
                        cursor.getInt(1), cursor.getInt(2),
                        cursor.getString(3), cursor.getString(4),
                        cursor.getString(5), cursor.getInt(6),
                        cursor.getString(7), cursor.getInt(8));
                cursor.close();
                database.close();
                return additionalInfo;
            }
            cursor.close();
        }
        database.close();

        return null;
    }

    // inserting records into TABLE_USER_INFO
    // Required only first time to insert records into UserInfo table
    //TODO: have an alternate method to insert records into USERINFO table
    // like a different screen with admin credentials
    public void addUserInfo() {

        database = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(USER_NAME, "nagu");
        values.put(PASSWORD, "Nagu");
        database.insert(TABLE_USER_INFO, null, values);

        values.put(USER_NAME, "anjan");
        values.put(PASSWORD, "Anjan");
        database.insert(TABLE_USER_INFO, null, values);

        values.put(USER_NAME, "gahan");
        values.put(PASSWORD, "Gahan");
        database.insert(TABLE_USER_INFO, null, values);

        database.close();
    }
}
