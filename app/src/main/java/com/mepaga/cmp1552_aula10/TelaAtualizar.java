package com.mepaga.cmp1552_aula10;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import com.mepaga.cmp1552_aula10.databinding.TelaAtualizarBinding;
import com.mepaga.cmp1552_aula10.model.Contato;
import com.mepaga.cmp1552_aula10.service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// EXERCÍCIO: atualizar nome e telefone de um contato pelo ID
public class TelaAtualizar extends AppCompatActivity {

    private TelaAtualizarBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = TelaAtualizarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Navegacao.configurar(this, binding.barra, binding.main);

        binding.btnAtualizar.setOnClickListener(v -> atualizarContato());
    }

    private void atualizarContato() {
        String id = binding.idAtualizar.getText().toString().trim();
        String nome = binding.nomeAtualizar.getText().toString().trim();
        String telefone = binding.telefoneAtualizar.getText().toString().trim();

        if (id.isEmpty() || nome.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Preencha ID, nome e telefone", Toast.LENGTH_SHORT).show();
            return;
        }

        // id = null -> o Gson não envia "id" no JSON; só nome e telefone mudam
        Contato contato = new Contato(null, nome, telefone);

        // "eq." = igual a  ->  PATCH /agenda?id=eq.<id>
        RetrofitClient.getApi().atualizarContato("eq." + id, contato, "return=representation")
                .enqueue(new Callback<List<Contato>>() {
                    @Override
                    public void onResponse(@NonNull Call<List<Contato>> call,
                                           @NonNull Response<List<Contato>> response) {
                        if (response.isSuccessful() && response.body() != null
                                && !response.body().isEmpty()) {
                            Toast.makeText(TelaAtualizar.this, "Contato atualizado!",
                                    Toast.LENGTH_SHORT).show();
                            binding.idAtualizar.setText("");
                            binding.nomeAtualizar.setText("");
                            binding.telefoneAtualizar.setText("");
                        } else if (response.isSuccessful()) {
                            Toast.makeText(TelaAtualizar.this,
                                    "Nenhum contato encontrado com esse ID",
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(TelaAtualizar.this,
                                    "Erro ao atualizar: " + response.code(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<List<Contato>> call, @NonNull Throwable t) {
                        Toast.makeText(TelaAtualizar.this, "Falha: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
