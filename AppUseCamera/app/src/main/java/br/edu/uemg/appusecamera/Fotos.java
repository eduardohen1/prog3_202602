package br.edu.uemg.appusecamera;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Fotos extends AppCompatActivity {

    ListView listaFotos;
    ArrayAdapter<String> adapter;
    List<String> nomes = new ArrayList<>();
    File pasta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fotos);

        //mesma pasta usada pelo MainActivity para salvar as fotos
        pasta = new File(getExternalFilesDir(null), "midias");
        listaFotos = findViewById(R.id.listaFotos);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, nomes);
        listaFotos.setAdapter(adapter);
        carregarFotos();

        //ao tocar/clicar, devolver o caminho da foto para o MainActivity
        listaFotos.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView,
                                            View view, int position, long id) {
                        File foto = new File(pasta, nomes.get(position));
                        Intent resultado = new Intent();
                        resultado.putExtra("caminho", foto.getAbsolutePath());
                        setResult(RESULT_OK, resultado);
                        finish();
                    }
                }
        );
    }

    private void carregarFotos(){
        nomes.clear();
        File[] arquivos = pasta.listFiles();
        if(arquivos != null){
            for (File f : arquivos){
                //ignorar arquivos vazios(foto cancelada na câmera)
                if(f.getName().endsWith(".jpg") && f.length() > 0)
                    nomes.add(f.getName());
            }
        }
        //ordenar do mais recente
        Collections.sort(nomes, Collections.reverseOrder());
        adapter.notifyDataSetChanged();
    }








}