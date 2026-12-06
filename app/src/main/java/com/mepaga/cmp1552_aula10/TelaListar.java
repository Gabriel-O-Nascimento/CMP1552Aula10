package com.mepaga.cmp1552_aula10;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

import com.mepaga.cmp1552_aula10.adapter.ContatoAdapter;
import com.mepaga.cmp1552_aula10.databinding.TelaListarBinding;
import com.mepaga.cmp1552_aula10.model.Contato;
import com.mepaga.cmp1552_aula10.service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TelaListar extends AppCompatActivity {

    private TelaListarBinding binding;
    private final ContatoAdapter adapter = new ContatoAdapter();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = TelaListarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Navegacao.configurar(this, binding.barra, binding.main);

        binding.recyclerViewContatos.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewContatos.setAdapter(adapter);

        carregarContatos();
    }

    private void carregarContatos() {
        RetrofitClient.getApi().buscarContatos("*", "nome.asc")
                .enqueue(new Callback<List<Contato>>() {
                    @Override
                    public void onResponse(@NonNull Call<List<Contato>> call,
                                           @NonNull Response<List<Contato>> response) {
                        if (response.isSuccessful()) {
                            adapter.setContatos(response.body());
                        } else {
                            Toast.makeText(TelaListar.this, "Erro: " + response.code(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<List<Contato>> call, @NonNull Throwable t) {
                        Toast.makeText(TelaListar.this, "Falha: " + t.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
