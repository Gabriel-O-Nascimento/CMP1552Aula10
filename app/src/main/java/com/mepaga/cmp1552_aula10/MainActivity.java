package com.mepaga.cmp1552_aula10;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import com.mepaga.cmp1552_aula10.databinding.ActivityMainBinding;
import com.mepaga.cmp1552_aula10.model.Contato;
import com.mepaga.cmp1552_aula10.service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// Tela "Buscar": busca um contato pelo ID
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Navegacao.configurar(this, binding.barra, binding.main);

        binding.btn.setOnClickListener(v -> buscarPorId());
    }

    private void buscarPorId() {
        String id = binding.id.getText().toString().trim();
        if (id.isEmpty()) {
            Toast.makeText(this, "Informe o ID", Toast.LENGTH_SHORT).show();
            return;
        }

        RetrofitClient.getApi().buscarPorId("eq." + id, "*")
                .enqueue(new Callback<List<Contato>>() {
                    @Override
                    public void onResponse(@NonNull Call<List<Contato>> call,
                                           @NonNull Response<List<Contato>> response) {
                        if (response.isSuccessful() && response.body() != null
                                && !response.body().isEmpty()) {
                            Contato contato = response.body().get(0);
                            binding.nome.setText("Nome: " + contato.getNome());
                            binding.telefone.setText("Telefone: " + contato.getTelefone());
                        } else {
                            binding.nome.setText("Nome");
                            binding.telefone.setText("Telefone");
                            Toast.makeText(MainActivity.this,
                                    response.isSuccessful() ? "Contato não encontrado"
                                            : "Erro: " + response.code(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<List<Contato>> call, @NonNull Throwable t) {
                        Toast.makeText(MainActivity.this, "Falha: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
