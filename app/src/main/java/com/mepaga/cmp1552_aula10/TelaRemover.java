package com.mepaga.cmp1552_aula10;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import com.mepaga.cmp1552_aula10.databinding.TelaRemoverBinding;
import com.mepaga.cmp1552_aula10.model.Contato;
import com.mepaga.cmp1552_aula10.service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// EXERCÍCIO: remover contato pelo ID
public class TelaRemover extends AppCompatActivity {

    private TelaRemoverBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = TelaRemoverBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Navegacao.configurar(this, binding.barra, binding.main);

        binding.btnRemover.setOnClickListener(v -> removerContato());
    }

    private void removerContato() {
        String id = binding.idRemover.getText().toString().trim();
        if (id.isEmpty()) {
            Toast.makeText(this, "Informe o ID do contato", Toast.LENGTH_SHORT).show();
            return;
        }

        // "eq." = igual a  ->  DELETE /agenda?id=eq.<id>
        RetrofitClient.getApi().removerContato("eq." + id, "return=representation")
                .enqueue(new Callback<List<Contato>>() {
                    @Override
                    public void onResponse(@NonNull Call<List<Contato>> call,
                                           @NonNull Response<List<Contato>> response) {
                        if (response.isSuccessful() && response.body() != null
                                && !response.body().isEmpty()) {
                            Contato removido = response.body().get(0);
                            Toast.makeText(TelaRemover.this,
                                    "Contato " + removido.getNome() + " removido!",
                                    Toast.LENGTH_SHORT).show();
                            binding.idRemover.setText("");
                        } else if (response.isSuccessful()) {
                            Toast.makeText(TelaRemover.this,
                                    "Nenhum contato encontrado com esse ID",
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(TelaRemover.this,
                                    "Erro ao remover: " + response.code(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<List<Contato>> call, @NonNull Throwable t) {
                        Toast.makeText(TelaRemover.this, "Falha: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
