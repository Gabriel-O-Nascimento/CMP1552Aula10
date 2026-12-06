package com.mepaga.cmp1552_aula10.service;

import java.util.List;

import com.mepaga.cmp1552_aula10.model.Contato;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface SupabaseApiService {

    // CREATE: Insere um novo contato
    @POST("agenda")
    Call<Void> inserirContato(@Body Contato contato, @Header("Prefer") String prefer);

    // READ: Busca todos os contatos (ex: select=*, order=nome.asc)
    @GET("agenda")
    Call<List<Contato>> buscarContatos(@Query("select") String select,
                                       @Query("order") String order);

    // READ: Busca um contato pelo id  ->  GET /agenda?id=eq.5&select=*
    @GET("agenda")
    Call<List<Contato>> buscarPorId(@Query("id") String filtroId,
                                    @Query("select") String select);

    // ===================== EXERCÍCIO =====================

    // UPDATE: Atualiza o contato  ->  PATCH /agenda?id=eq.5
    // Prefer "return=representation" faz o Supabase devolver a linha alterada
    @PATCH("agenda")
    Call<List<Contato>> atualizarContato(@Query("id") String filtroId,
                                         @Body Contato contato,
                                         @Header("Prefer") String prefer);

    // DELETE: Remove o contato  ->  DELETE /agenda?id=eq.5
    @DELETE("agenda")
    Call<List<Contato>> removerContato(@Query("id") String filtroId,
                                       @Header("Prefer") String prefer);
}
