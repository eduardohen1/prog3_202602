package br.edu.uemg.appusecamera;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    //sincronizar componentes da tela
    ImageView imageView;
    Button btnTirarFoto, btnGravar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //checar se tenho a permissão da câmera
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED
        ){
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    0
            );
        }
        //cast ou parse -- xml -> java
        imageView    = (ImageView) findViewById(R.id.imageView);
        btnTirarFoto = (Button) findViewById(R.id.btnFoto);
        btnGravar    = (Button) findViewById(R.id.btnFoto);
        //métodos de ação dos botões
        btnTirarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tirarFoto();
            }
        });

    }

    public void tirarFoto(){
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        //startActivityForResult
        startActivityForResult(intent, 1); //telinha de captura
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if(requestCode == 1 && resultCode == RESULT_OK){
            Bundle extras = data.getExtras(); //pego a imagem da telinha de captura
            Bitmap imagem = (Bitmap) extras.get("data"); //imagem e transformar em Bitmap
            imageView.setImageBitmap(imagem); //joga a imagem capturada no imageView
        }
        super.onActivityResult(requestCode, resultCode, data);
    }











}