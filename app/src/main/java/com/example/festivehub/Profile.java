package com.example.festivehub;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Profile extends AppCompatActivity {

    EditText name_P, email_P, contact_P, password_P, confirm_password_P;
    Button edit_p, update_p, logout_m, delete_m ;
    ImageView back;
    SharedPreferences sp;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        db = openOrCreateDatabase(ConstatSP.DataB, MODE_PRIVATE, null);
        sp = getSharedPreferences(ConstatSP.DataB, MODE_PRIVATE);
        String email = sp.getString(ConstatSP.email, null);


        String userTable = "CREATE TABLE IF NOT EXISTS user(userId INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR (30), email VARCHAR (30), contact VARCHAR (10), password VARCHAR (30))";
        db.execSQL(userTable);

        name_P = findViewById(R.id.name_profile);
        email_P = findViewById(R.id.email_profile);
        contact_P = findViewById(R.id.contact_profile);
        password_P = findViewById(R.id.password_profile);
        confirm_password_P = findViewById(R.id.confirm_password_profile);
        edit_p = findViewById(R.id.profile_btn);
        update_p = findViewById(R.id.update_profile_btn);
        back = findViewById(R.id.back);
        logout_m = findViewById(R.id.logout);
        delete_m = findViewById(R.id.delete_btn);

        name_P.setText(sp.getString(ConstatSP.name, null));
        email_P.setText(sp.getString(ConstatSP.email, null));
        contact_P.setText(sp.getString(ConstatSP.contact, null));
        password_P.setText(sp.getString(ConstatSP.password, null));

        setData(false);

        back.setOnClickListener(view -> {
            startActivity(new Intent(Profile.this, MainActivity.class));
            finish();
        });

        logout_m.setOnClickListener(view -> {
            startActivity(new Intent(Profile.this, SignUp.class));
            sp.edit().clear().commit();
            Toast.makeText(this, "Logout Successful", Toast.LENGTH_SHORT).show();
            finish();
        });

        delete_m.setOnClickListener(view -> {
            String delete = "DELETE FROM user WHERE email= '" + email + "'";
            db.execSQL(delete);
            startActivity(new Intent(Profile.this, Login.class));
            sp.edit().clear().commit();
            Toast.makeText(this, "Profile Deleted Successfully", Toast.LENGTH_SHORT).show();
            finish();
        });

        edit_p.setOnClickListener(view -> {
            setData(true);
            confirm_password_P.setVisibility(View.VISIBLE);
            update_p.setVisibility(View.VISIBLE);
            edit_p.setVisibility(View.GONE);
        });

        update_p.setOnClickListener(view -> {
            String name = name_P.getText().toString().trim();
//            String email = email_P.getText().toString().trim();
            String contact = contact_P.getText().toString().trim();
            String password = password_P.getText().toString().trim();
            String confirmPassword = confirm_password_P.getText().toString().trim();

            if (!password.equals(confirmPassword)) {
                confirm_password_P.setError("Passwords do not match");
                return;
            }

            ContentValues values = new ContentValues();
            values.put("name", name);
            values.put("email", email);
            values.put("contact", contact);
            values.put("password", password);

            int uId = sp.getInt(ConstatSP.userid, 0);
            
            int rowsAffected = db.update("user", values, "userId = ?", new String[]{String.valueOf(uId)});

            if (rowsAffected > 0) {
                sp.edit()
                        .putString(ConstatSP.name, name)
                        .putString(ConstatSP.email, email)
                        .putString(ConstatSP.contact, contact)
                        .putString(ConstatSP.password, password)
                        .commit();

                Toast.makeText(Profile.this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();

                edit_p.setVisibility(View.VISIBLE);
                confirm_password_P.setVisibility(View.GONE);
                update_p.setVisibility(View.GONE);
                setData(false);
            } else {
                Toast.makeText(Profile.this, "Update Failed: User ID not found", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setData(boolean b) {
        name_P.setEnabled(b);
        email_P.setEnabled(b);
        contact_P.setEnabled(b);
        password_P.setEnabled(b);
    }
}
