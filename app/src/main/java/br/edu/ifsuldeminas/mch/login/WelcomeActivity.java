package br.edu.ifsuldeminas.mch.login;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import org.jspecify.annotations.NonNull;

import java.text.MessageFormat;

public class WelcomeActivity extends AppCompatActivity {

    private Button buttonTakePicture;
    private ImageView imageViewPicture;

    private static final int REQUEST_PICTURE_CODE = 987654321;

    private Intent resultIntent;

    private static final String RESULT_KEY = "resultado";
    private ActivityResultLauncher<Intent> cameraLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_welcome_id), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intentQueChamou = getIntent();
        String userName = intentQueChamou.getStringExtra("user_name");

        String finalMessage = MessageFormat.format("{0} {1}!", getString(R.string.welcome_message), userName);

        View viewLayout = findViewById(R.id.activity_welcome_id);
        Snackbar snackbar = Snackbar.make(viewLayout, finalMessage, Snackbar.LENGTH_LONG);
        snackbar.show();

        buttonTakePicture = findViewById(R.id.buttonTakePictureId);
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(cameraIntent);
        imageViewPicture = findViewById(R.id.imageViewPictureId);

        buttonTakePicture.setOnClickListener((View view) -> {
            Intent takePicIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(takePicIntent, REQUEST_PICTURE_CODE);
        });
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {

                        Bitmap foto = (Bitmap) result.getData().getExtras().get("data");

                        Intent intent = new Intent();
                        intent.putExtra("foto", foto);

                        setResult(RESULT_OK, intent);
                        finish();
                    }
                }
        );

        resultIntent = new Intent();
        resultIntent.putExtra("resultado", "Não bateu a foto");
        setResult(Activity.RESULT_OK, resultIntent);
    }

    // Dar suporte ao Botão up navigation (<--)
    @Override
    public boolean onSupportNavigateUp(){
        finish();
        return true;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_PICTURE_CODE){
            if(data != null){
                Bundle extras = data.getExtras();

                if (extras != null){
                    Bitmap image = (Bitmap) extras.get("data");
                    imageViewPicture.setImageBitmap(image);

                    resultIntent.putExtra(RESULT_KEY, "Bateu a foto");
                }
            }
        }
    }
}