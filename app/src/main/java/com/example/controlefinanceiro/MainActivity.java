package com.example.controlefinanceiro;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText descricao;
    private EditText valor;
    private Button salvar, excluir;
    private TextView resultado;
    private ListView ListViewGastos;

    private BancoDados db;
    private List<Gasto> listaGasto = new ArrayList<>();
    private ArrayAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //TODO - declarar meus atributos de classe - FEITO
        // TODO - inicializar meus atributos de classes
        //TODO - inserir gasto no banco de dados
        //TODO - mostrar todos os gastos
        //TODO - excluir um gasto
        // TODO - exibir o total de gasto na tela
        descricao = findViewById(R.id.editTextDescricao);
        valor = findViewById(R.id.editTextValor);
        salvar = findViewById(R.id.buttonSalvar);
        excluir = findViewById(R.id.buttonRemover);
        resultado = findViewById(R.id.textViewResultado);
        ListViewGastos = findViewById(R.id.listViewGastos);
        db = Room.databaseBuilder(getApplicationContext(), BancoDados.class, "gastos.db").build();
        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, listaGasto);
        ListViewGastos.setAdapter(adapter);
        buscarTodosGastos();

        salvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                salvarGasto();
            }
        });

        excluir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removerGasto();
            }
        });
    }

    private void salvarGasto() {
        String valorInserido = valor.getText().toString();
        String descricaoInserida = descricao.getText().toString();

        if (valorInserido.isEmpty() || descricaoInserida.isEmpty()) {
            //TODO - EXIBIR MENSAGEM PRO USUÁRIO INFORMANDO QUE ALGUM DADO NÃO FOI INFORMADO
        }
    else{
        Gasto gastoAtual = new Gasto();
        gastoAtual.setValor(Double.parseDouble(valorInserido));
        gastoAtual.setDescricao(descricaoInserida);
        new Thread(new Runnable() {
            @Override
            public void run() {
                db.gastoDAO().insertGasto(gastoAtual);
            }
        }).start();
        }
    }

    private void buscarTodosGastos() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<Gasto> resultado = db.gastoDAO().buscarTodosGastos();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        listaGasto.clear();
                        listaGasto.addAll(resultado);
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        }).start();
    }
    private void removerGasto () {
        new Thread(new Runnable() {
            @Override
            public void run() {
                Gasto remover = db.gastoDAO().buscarUltimoGasto();
                db.gastoDAO().excluirGasto(remover);
                buscarTodosGastos();
            }
        }).start();

    }
}
