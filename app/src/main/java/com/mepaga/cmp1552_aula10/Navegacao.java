package com.mepaga.cmp1552_aula10;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mepaga.cmp1552_aula10.databinding.BarraNavegacaoBinding;

// Liga os botões da barra inferior (igual em todas as telas)
public class Navegacao {

    public static void configurar(Activity atual, BarraNavegacaoBinding barra, View raiz) {
        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets s = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(s.left, s.top, s.right, s.bottom);
            return insets;
        });

        ligar(atual, barra.navBuscar, MainActivity.class);
        ligar(atual, barra.navRemover, TelaRemover.class);
        ligar(atual, barra.navInserir, TelaInserir.class);
        ligar(atual, barra.navListar, TelaListar.class);
        ligar(atual, barra.navAtualizar, TelaAtualizar.class);
    }

    private static void ligar(Activity atual, View botao, Class<?> destino) {
        if (atual.getClass() == destino) {
            botao.setEnabled(false); // tela atual fica desabilitada
            return;
        }
        botao.setOnClickListener(v -> {
            atual.startActivity(new Intent(atual, destino));
            atual.finish();
        });
    }
}
