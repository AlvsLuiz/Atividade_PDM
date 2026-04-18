 package br.edu.ifsuldeminas.mch.login;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;


import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String USER_NAME = "Lucas";
    private static final String PW = "123";
    private static final String LOG_TAG = "login_activity_main";
    private Button buttonLogin;
    private Button buttonRegister;
    private Button buttonForgotPW;

    private EditText editTextUser;
    private EditText editTextPW;

    ImageView imageViewFoto;
    private ActivityResultLauncher<Intent> launcher;
    private ActivityResultLauncher<String> startWelcomeActLaucher = registerForActivityResult
            (new SimpleContract(), new ActivityResultCallback<String>() {
                @Override
                public void onActivityResult(String result) {
                    if (result == null || result.isBlank())
                        return;
                    Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();
                }
            });


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imageViewFoto = findViewById(R.id.imageViewFoto);
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {

                        Bitmap foto = (Bitmap) result.getData().getExtras().get("foto");
                        imageViewFoto.setImageBitmap(foto);
                    }
                }
        );

        buttonLogin = findViewById(R.id.buttonLoginId);
        buttonRegister = findViewById(R.id.buttonRegisterId);
        buttonForgotPW = findViewById(R.id.buttonForgotPWId);
        editTextUser = findViewById(R.id.textInputEditTextUserId);
        editTextPW = findViewById(R.id.textInputEditTextPwId);

        // Classe interna
        buttonLogin.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String userName = editTextUser.getText().toString();
                String userPW = editTextPW.getText().toString();

                if(USER_NAME.equals(userName) && PW.equals(userPW)){
                    Intent welcomeIntent = new Intent(getApplicationContext(), WelcomeActivity.class);

                    welcomeIntent.putExtra(userName, userPW);

                    startActivity(welcomeIntent);
                }else{
                    Toast toast = Toast.makeText(getBaseContext(), R.string.invalid_user_or_pw, Toast.LENGTH_LONG);
                    toast.show();

                    editTextUser.requestFocus();
                }
            }
        });

        // Classe externa
        buttonRegister.setOnClickListener(new RegisterClickListener());

        // Lambdas com interface SAM
        buttonForgotPW.setOnClickListener((View view) -> {
            Toast.makeText(view.getContext(), R.string.button_forgot_pw_clicked, Toast.LENGTH_SHORT).show();
        });

        Log.i(LOG_TAG,"Método onCreate da MainActivity executou com sucesso!");
    }

    @Override
    protected void onDestroy(){
        super.onDestroy();
        Log.i(LOG_TAG, "MainActivity foi fechada");
    }

    @Override
    protected void onStart(){
        super.onStart();
        Log.i(LOG_TAG, "ActivityMain passou pelo onStart");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i(LOG_TAG, "ActivityMain passou pelo onRestart");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(LOG_TAG, "ActivityMain passou pelo onPause");
    }

    @Override
    protected void onResume(){
        super.onResume();
        Log.i(LOG_TAG, "Activity passou pelo onResume");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(LOG_TAG, "Activity passou pelo onStop");
    }
}
