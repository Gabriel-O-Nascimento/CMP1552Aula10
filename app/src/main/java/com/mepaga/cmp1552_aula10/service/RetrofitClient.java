package com.mepaga.cmp1552_aula10.service;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    // TODO: coloque aqui a URL e a chave do SEU projeto Supabase
    // (Project Settings -> Data API / API Keys)
    private static final String SUPABASE_URL = "https://oosrwkrkgnhvlesekalm.supabase.co";
    private static final String SUPABASE_ANON_KEY = "sb_publishable_NiaJL_5ItJcMGvkPgXND0w_j0b3G041";
    // Funciona com ou sem a "/" no final da URL
    private static final String BASE_URL =
            (SUPABASE_URL.endsWith("/") ? SUPABASE_URL : SUPABASE_URL + "/") + "rest/v1/";

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            // Interceptor para log (debug)
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            // Interceptor para adicionar os headers padrão
            OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
            httpClient.addInterceptor(chain -> {
                Request original = chain.request();
                Request request = original.newBuilder()
                        .header("apikey", SUPABASE_ANON_KEY)
                        // Chave nova (sb_publishable_) vai só no header "apikey".
                        // Se usar a chave antiga "anon" (começa com eyJ...), descomente:
                        // .header("Authorization", "Bearer " + SUPABASE_ANON_KEY)
                        .method(original.method(), original.body())
                        .build();
                return chain.proceed(request);
            });
            httpClient.addInterceptor(logging);

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(httpClient.build())
                    .build();
        }
        return retrofit;
    }

    public static SupabaseApiService getApi() {
        return getClient().create(SupabaseApiService.class);
    }
}
