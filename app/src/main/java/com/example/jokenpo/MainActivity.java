package com.example.jokenpo;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    TextView escolha, pontosJogador, pontosAdversario;
    String IA;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        escolha = findViewById(R.id.escolha);
        pontosJogador = findViewById(R.id.pontosJogador);
        pontosAdversario = findViewById(R.id.pontosAdversario);
    }
    public void programarIA(){
        Random rand = new Random();
        int opcao;
        opcao = rand.nextInt(3);
        if(opcao == 0){
            IA = "Tesoura";
        }
        else if(opcao == 1){
            IA = "Papel";
        }
        else{
            IA = "Pedra";
        }
    }

    public void clicarPedra(View view) {
        programarIA();
        if(IA.equals("Tesoura")){
            pontosJogador.setText("Jogador ganhou!");
            pontosAdversario.setText("Adversário perdeu!");
        }
        if(IA.equals("Pedra")){
            pontosJogador.setText("Houve um empate!");
            pontosAdversario.setText("Houve um empate!");
        }
        if(IA.equals("Papel")){
            pontosJogador.setText("Jogador perdeu!");
            pontosAdversario.setText("Adversário ganhou!");
        }
    }

    public void clicarPapel(View view) {
        programarIA();
        if(IA.equals("Tesoura")){
            pontosJogador.setText("Jogador perdeu!");
            pontosAdversario.setText("Adversário ganhou!");
        }
        if(IA.equals("Pedra")){
            pontosJogador.setText("Jogador ganhou!");
            pontosAdversario.setText("Adversário perdeu!");
        }
        if(IA.equals("Papel")){
            pontosJogador.setText("Houve um empate!");
            pontosAdversario.setText("Houve um empate!");
        }
    }

    public void clicarTesoura(View view) {
        programarIA();
        if(IA.equals("Tesoura")){
            pontosJogador.setText("Houve um empate!");
            pontosAdversario.setText("Houve um empate!");
        }
        if(IA.equals("Pedra")){
            pontosJogador.setText("Jogador perdeu!");
            pontosAdversario.setText("Adversário ganhou!");
        }
        if(IA.equals("Papel")){
            pontosJogador.setText("Jogador ganhou!");
            pontosAdversario.setText("Adversário perdeu!");
        }
    }
}