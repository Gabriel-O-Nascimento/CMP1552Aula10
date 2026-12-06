package com.mepaga.cmp1552_aula10.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.mepaga.cmp1552_aula10.databinding.ListaContatoBinding;
import com.mepaga.cmp1552_aula10.model.Contato;

public class ContatoAdapter extends RecyclerView.Adapter<ContatoAdapter.ViewHolder> {

    private final List<Contato> listaContatos = new ArrayList<>();

    public void setContatos(List<Contato> contatos) {
        this.listaContatos.clear();
        if (contatos != null) {
            this.listaContatos.addAll(contatos);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ListaContatoBinding binding = ListaContatoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(listaContatos.get(position));
    }

    @Override
    public int getItemCount() { return listaContatos.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ListaContatoBinding binding;

        public ViewHolder(ListaContatoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Contato contato) {
            binding.id.setText(contato.getId() != null ? contato.getId() : "");
            binding.nome.setText(contato.getNome() != null ? contato.getNome() : "");
            binding.telefone.setText(contato.getTelefone() != null ? contato.getTelefone() : "");
        }
    }
}
