package br.edu.uemg.appcadprodutos;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import java.util.ArrayList;

import br.edu.uemg.appcadprodutos.DAO.ProdutosDAO;
import br.edu.uemg.appcadprodutos.Model.ProdutosModel;

public class MainActivity extends AppCompatActivity {

    //Argumentos
    ListView lstProdutos;
    ProdutosDAO produtosDAO;
    ArrayList<ProdutosModel> listaProdutos;
    ProdutosModel produtosModel;
    ArrayAdapter adapter;
    Button btnCadastrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCadastrar = (Button) findViewById(R.id.btnCadastrar); //link entre XML e Java
        btnCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //onde estou e para onde vou ONCOTÔ PROCOVÔ
                Intent intent = new Intent(MainActivity.this, Produtos.class);
                startActivity(intent); //start a tela
            }
        });
        lstProdutos = (ListView) findViewById(R.id.listaProdutos);
        lstProdutos.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view,
                                    int position, long id) {
                ProdutosModel selectProduto = (ProdutosModel)
                        adapterView.getItemAtPosition(position);
                Intent intent = new Intent(MainActivity.this, Produtos.class);
                //Parâmetro para passar o objeto selecionado para a tela de edição
                intent.putExtra("selectProduto", selectProduto);
                startActivity(intent);
            }
        });
        lstProdutos.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view,
                                           int position, long id) {
                produtosModel = (ProdutosModel) adapterView.getItemAtPosition(position);
                return false;
            }
        });
        //context menu
        registerForContextMenu(lstProdutos);

    }

    public void carregarListaProdutos(){
        produtosDAO = new ProdutosDAO(MainActivity.this);
        listaProdutos = produtosDAO.listarProdutos();
        produtosDAO.close();
        if(listaProdutos != null){
            adapter = new ArrayAdapter<ProdutosModel>
                    (MainActivity.this, android.R.layout.simple_list_item_1, listaProdutos);
            lstProdutos.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarListaProdutos();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        MenuItem menuDelete = menu.add("Deletar produto");
        menuDelete.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(@NonNull MenuItem menuItem) {
                produtosDAO = new ProdutosDAO(MainActivity.this);
                produtosDAO.deletarProduto(produtosModel);
                produtosDAO.close();
                carregarListaProdutos();
                return true;
            }
        });
    }
}