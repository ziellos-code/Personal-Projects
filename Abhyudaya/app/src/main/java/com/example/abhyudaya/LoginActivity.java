package com.example.abhyudaya;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener{

    Button btnLogin;
    ImageView imgEye;
    EditText edtUsername, edtPassword;
    Boolean passwordFlag = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        imgEye.setOnClickListener(this);
        btnLogin.setOnClickListener(this);

    }

    private void initViews() {
        btnLogin = findViewById(R.id.btnLogin);
        imgEye = findViewById(R.id.imgEye);
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.imgEye: {
                passwordFlag = !passwordFlag;
                if (passwordFlag) {
                    edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    imgEye.setImageDrawable(getResources().getDrawable(R.drawable.ic_passwordhide));
                } else {
                    edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_NORMAL);
                    imgEye.setImageDrawable(getResources().getDrawable(R.drawable.ic_passwordshow));
                }
                break;
            }
            case R.id.btnLogin:
                String userName = edtUsername.getText().toString();
                String passWord = edtPassword.getText().toString();

                MyDBHelper dbHelper = new MyDBHelper(this);

                if (dbHelper.verifyUserCredentials(userName, passWord)) {
                    Intent intent = new Intent(LoginActivity.this, PersonalInfoActivity.class);
                    startActivity(intent);
                }
                else {
                    //TODO: toast is not visible
                    Toast.makeText(this, "Username and Password are incorrect", Toast.LENGTH_LONG).show();
                }
                break;
            default:
                break;
        }
    }

}