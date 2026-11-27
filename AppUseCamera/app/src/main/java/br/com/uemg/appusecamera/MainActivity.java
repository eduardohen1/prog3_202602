package br.com.uemg.appusecamera;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;
import android.net.Uri;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import br.edu.uemg.appusecamera.Fotos;
import br.edu.uemg.appusecamera.R;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    Button btnTirarFoto;
    Button btnGravar;
    Button btnVerFoto;
    File arquivoFoto;
    File arquivoVideo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //checar se tenho a permissão de câmera
        if(ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, 0);
        }

        //cast
        imageView = (ImageView) findViewById(R.id.imageView);
        btnTirarFoto = (Button) findViewById(R.id.btnFoto);
        btnTirarFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tirarFoto();
            }
        });

        btnVerFoto = (Button) findViewById(R.id.btnVerFotos);
        btnVerFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        MainActivity.this,
                        Fotos.class
                );
                startActivityForResult(intent, 2);
            }
        });

    }

    public void tirarFoto(){
        String dataHora =
                new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                        .format(new Date());
        arquivoFoto = new File(
                obterPastaMidias(),
                "FOTO_" + dataHora + ".jpg"
        );
        //cria o arquivo de foto
        Uri uriFoto = FileProvider.getUriForFile(
                this,
                getPackageName() + ".fileprovider",
                arquivoFoto
        );
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        //passa o caminho do arquivo para a câmera
        intent.putExtra(MediaStore.EXTRA_OUTPUT, uriFoto);
        intent.addFlags(
                Intent.FLAG_GRANT_READ_URI_PERMISSION |
                Intent.FLAG_GRANT_WRITE_URI_PERMISSION
        );
        startActivityForResult(intent,1);
    }

    private File obterPastaMidias(){
        File pasta = new File(getExternalFilesDir(null),
                "midias");
        //se a pasta não existir, cria a pasta
        if(!pasta.exists())
            pasta.mkdirs();
        return pasta;
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    @Nullable Intent data) {
        if(requestCode == 1 && resultCode == RESULT_OK){
            /*Bundle extras = data.getExtras();
            Bitmap imagem = (Bitmap) extras.get("data");
            imageView.setImageBitmap(imagem);*/
            if(arquivoFoto != null && arquivoFoto.exists()) {
                Bitmap imagem = BitmapFactory.decodeFile(
                        arquivoFoto.getAbsolutePath()
                );
                imageView.setImageBitmap(imagem);
                //exibe o caminho do arquivo de foto em um Toast
                Toast.makeText(
                        this,
                        "Foto salva em: " + arquivoFoto.getAbsolutePath(),
                        Toast.LENGTH_LONG
                ).show();
            }
            if(requestCode == 2 && resultCode == RESULT_OK && data != null){
                String caminho = data.getStringExtra("caminho");
                imageView.setImageBitmap(BitmapFactory.decodeFile(caminho));
            }
        }
        super.onActivityResult(requestCode, resultCode, data );
    }
}