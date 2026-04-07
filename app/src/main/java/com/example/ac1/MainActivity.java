package com.example.ac1;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edtTitulo, edtDisciplina, edtData, edtDescricao;
    Spinner spPrioridade;
    CheckBox chkConcluida;
    Button btnSalvar;
    ListView listView;

    DBHelper db;
    ArrayList<Tarefa> lista;
    ArrayAdapter<String> adapter;

    int posicaoSelecionada = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        edtTitulo = findViewById(R.id.edtTitulo);
        edtDisciplina = findViewById(R.id.edtDisciplina);
        edtData = findViewById(R.id.edtData);
        edtDescricao = findViewById(R.id.edtDescricao);
        spPrioridade = findViewById(R.id.spPrioridade);
        chkConcluida = findViewById(R.id.chkConcluida);
        btnSalvar = findViewById(R.id.btnSalvar);
        listView = findViewById(R.id.listView);

        db = new DBHelper(this);


        String[] prioridades = {"Baixa", "Média", "Alta"};
        ArrayAdapter<String> spAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                prioridades
        );
        spAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPrioridade.setAdapter(spAdapter);


        carregarLista();


        btnSalvar.setOnClickListener(v -> {


            if (edtTitulo.getText().toString().isEmpty()) {
                edtTitulo.setError("Campo obrigatório");
                return;
            }

            if (edtDisciplina.getText().toString().isEmpty()) {
                edtDisciplina.setError("Campo obrigatório");
                return;
            }

            if (edtData.getText().toString().isEmpty()) {
                edtData.setError("Campo obrigatório");
                return;
            }


            Tarefa t = new Tarefa();
            t.titulo = edtTitulo.getText().toString();
            t.disciplina = edtDisciplina.getText().toString();
            t.data = edtData.getText().toString();
            t.prioridade = spPrioridade.getSelectedItem().toString();
            t.descricao = edtDescricao.getText().toString();
            t.concluida = chkConcluida.isChecked();


            if (posicaoSelecionada == -1) {
                db.inserir(t);
            } else {
                t.id = lista.get(posicaoSelecionada).id;
                db.atualizar(t);
                posicaoSelecionada = -1;
            }

            limparCampos();
            carregarLista();
        });


        listView.setOnItemClickListener((parent, view, position, id) -> {

            Tarefa t = lista.get(position);

            edtTitulo.setText(t.titulo);
            edtDisciplina.setText(t.disciplina);
            edtData.setText(t.data);
            edtDescricao.setText(t.descricao);
            chkConcluida.setChecked(t.concluida);

            posicaoSelecionada = position;
        });


        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            db.excluir(lista.get(position).id);
            carregarLista();
            return true;
        });
    }


    private void carregarLista() {
        lista = db.listar();

        ArrayList<String> dados = new ArrayList<>();

        for (Tarefa t : lista) {
            dados.add(t.titulo + " - " + t.disciplina + " - " + t.prioridade);
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dados
        );

        listView.setAdapter(adapter);
    }


    private void limparCampos() {
        edtTitulo.setText("");
        edtDisciplina.setText("");
        edtData.setText("");
        edtDescricao.setText("");
        chkConcluida.setChecked(false);
    }
}