package br.edu.uemg.appcadprodutos.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.media.session.MediaSessionManager;

import java.util.ArrayList;

import br.edu.uemg.appcadprodutos.Model.ProdutosModel;

public class ProdutosDAO extends SQLiteOpenHelper {
    private static final String DATABASE = "cadprodutos";
    private static final int VERSION = 1;
    public String msmErro = "";
    public ProdutosDAO(Context context){
        super(context, DATABASE, null, VERSION);
        msmErro = "";
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String sql = "CREATE TABLE produtos(" +
                "id         INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "nome       TEXT    NOT NULL, " +
                "descricao  TEXT    NOT NULL, " +
                "quantidade INTEGER NOT NULL DEFAULT 0);";
        sqLiteDatabase.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        if(oldVersion != newVersion){
            String sql = "DROP TABLE IF EXISTS produtos";
            sqLiteDatabase.execSQL(sql);
        }
    }

    public boolean salvarProduto(ProdutosModel produtosModel){
        try{
            ContentValues values = new ContentValues();
            values.put("nome", produtosModel.getNome());
            values.put("descricao", produtosModel.getDescricao());
            values.put("quantidade", produtosModel.getQuantidade());
            getWritableDatabase().insert("produtos", null, values);
            return true;
        }catch (Exception e){
            msmErro = e.getMessage();
            return false;
        }
    }

    public boolean alterarProduto(ProdutosModel produtosModel){
        try{
            ContentValues values = new ContentValues();
            values.put("nome", produtosModel.getNome());
            values.put("descricao", produtosModel.getDescricao());
            values.put("quantidade", produtosModel.getQuantidade());
            //ID??
            String[] args = {produtosModel.getId().toString()};
            getWritableDatabase().update("produtos", values, "id=?", args);
            return true;
        }catch (Exception e){
            msmErro = e.getMessage();
            return false;
        }
    }

    public boolean deletarProduto(ProdutosModel produtosModel){
        try{
            //ID??
            String[] args = {produtosModel.getId().toString()};
            getWritableDatabase().delete("produtos", "id=?", args);
            return true;
        }catch (Exception e){
            msmErro = e.getMessage();
            return false;
        }
    }

    //retornar a lista de produtos
    public ArrayList<ProdutosModel> listarProdutos(){
        String[] colunas = {"id", "nome", "descricao", "quantidade"};
        //Aqui pega o select do banco de daddos e retorna num tipo de ARRAY
        Cursor cursor = getWritableDatabase().query("produtos", colunas,
                null, null, null , null, null);
        ArrayList<ProdutosModel> resposta = new ArrayList<>();
        while(cursor.moveToNext()){
            ProdutosModel p = new ProdutosModel();
            p.setId(cursor.getLong(0));
            p.setNome(cursor.getString(1));
            p.setDescricao(cursor.getString(2));
            p.setQuantidade(cursor.getInt(3));
            resposta.add(p);
        }
        return resposta;
    }
















}
