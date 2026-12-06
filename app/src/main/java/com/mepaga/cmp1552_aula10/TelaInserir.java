package com.mepaga.cmp1552_aula10;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.mepaga.cmp1552_aula10.databinding.TelaInserirBinding;
import com.mepaga.cmp1552_aula10.model.Contato;
import com.mepaga.cmp1552_aula10.service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TelaInserir extends AppCompatActivity {

    private TelaInserirBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = TelaInserirBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Navegacao.configurar(this, binding.barra, binding.main);

        binding.btnInserir.setOnClickListener(v -> inserir());
    }

    private void inserir() {
        String nome = binding.nomeInserir.getText().toString().trim();
        String telefone = binding.telefoneInserir.getText().toString().trim();
        if (nome.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Preencha nome e telefone", Toast.LENGTH_SHORT).show();
            return;
        }

        // id = null: o Supabase gera o id automaticamente
        RetrofitClient.getApi().inserirContato(new Contato(null, nome, telefone), "return=minimal")
                .enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(TelaInserir.this, "Contato inserido!",
                                    Toast.LENGTH_SHORT).show();
                            binding.nomeInserir.setText("");
                            binding.telefoneInserir.setText("");
                        } else {
                            Toast.makeText(TelaInserir.this, "Erro: " + response.code(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                        Toast.makeText(TelaInserir.this, "Falha: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
