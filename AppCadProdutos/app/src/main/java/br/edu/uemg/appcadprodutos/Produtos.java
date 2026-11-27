package br.edu.uemg.appcadprodutos;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import br.edu.uemg.appcadprodutos.DAO.ProdutosDAO;
import br.edu.uemg.appcadprodutos.Model.ProdutosModel;

public class Produtos extends AppCompatActivity {

    EditText txtNomeProduto;
    EditText txtDescricaoProduto;
    EditText txtQuantidadeProduto;
    Button btnModificar;

    ProdutosModel produtosModel, editarProdutosModel;
    ProdutosDAO produtosDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_produtos);

        produtosModel = new ProdutosModel();
        produtosDAO = new ProdutosDAO(Produtos.this);
        Intent intent = getIntent();
        editarProdutosModel  = (ProdutosModel) intent.getSerializableExtra("selectProduto");
        txtNomeProduto       = (EditText) findViewById(R.id.nomeProduto);
        txtDescricaoProduto  = (EditText) findViewById(R.id.descricaoProduto);
        txtQuantidadeProduto = (EditText) findViewById(R.id.qteProduto);
        btnModificar         = (Button)   findViewById(R.id.btnModificar);
        //agora defino se é para salvar ou alterar
        if(editarProdutosModel != null){
            //alterar
            btnModificar.setText("Atualizar");
            txtNomeProduto.setText(editarProdutosModel.getNome());
            txtDescricaoProduto.setText(editarProdutosModel.getDescricao());
            txtQuantidadeProduto.setText(
               String.valueOf(
                    editarProdutosModel.getQuantidade()
               )
            );// String.valueOf converte int para String
            produtosModel.setId(editarProdutosModel.getId());
        }else{
            //salvar
            btnModificar.setText("Cadastrar");
        }
        btnModificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                produtosModel.setNome(txtNomeProduto.getText().toString());
                produtosModel.setDescricao(txtDescricaoProduto.getText().toString());
                produtosModel.setQuantidade(
                   Integer.parseInt(
                        txtQuantidadeProduto.getText().toString()
                   )
                ); //convertendo String para int
                if(btnModificar.getText().toString().toUpperCase().equals("CADASTRAR")){
                    produtosDAO.salvarProduto(produtosModel);
                }else{
                    produtosDAO.alterarProduto(produtosModel);
                }
                produtosDAO.close();
                finish();
            }
        });

    }
}