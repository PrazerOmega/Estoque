package com.example.estoque;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    ImageView imagem;
    TextView Texto;
    View Tela;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        imagem = findViewById(R.id.Imagem);
        Texto = findViewById(R.id.Texto);
        Tela = findViewById(R.id.main);

        Tela.setOnClickListener(v -> clickTela(v));


        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });*/
    }

    public void clickTela(View view){

        if(Math.random() < 0.5){
        imagem.setScaleX(-1);}
        else{
            imagem.setScaleX();
        }
    }


}