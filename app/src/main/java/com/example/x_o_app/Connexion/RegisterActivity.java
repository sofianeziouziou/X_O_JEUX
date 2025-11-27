package com.example.x_o_app.Connexion;




import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.x_o_app.Donnee.DataManager;
import com.example.x_o_app.R;

public class RegisterActivity extends AppCompatActivity {

    private EditText etRegUsername, etRegPassword;
    private Button btnRegister;
    private DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dataManager = new DataManager(this);

        etRegUsername = findViewById(R.id.etRegUsername);
        etRegPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleRegister();
            }
        });
    }

    private void handleRegister() {
        String username = etRegUsername.getText().toString().trim();
        String password = etRegPassword.getText().toString().trim();

        if (username.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un nom d'utilisateur", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un mot de passe", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 4) {
            Toast.makeText(this, "Le mot de passe doit contenir au moins 4 caracteres", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dataManager.registerUser(username, password)) {
            Toast.makeText(this, "Inscription reussie", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Ce nom d'utilisateur existe deja", Toast.LENGTH_SHORT).show();
        }
    }
}