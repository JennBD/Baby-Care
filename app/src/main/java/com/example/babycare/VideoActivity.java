package com.example.babycare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import com.example.babycare.Clases.ApiUser;
import com.example.babycare.Clases.BroadcastBabyResponse;

public class VideoActivity extends AppCompatActivity {

    private ExoPlayer player;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);


        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
        String token = sharedPreferences.getString("token", null);
        String userId = sharedPreferences.getString("userId", null);
        String babyId = sharedPreferences.getString("babyId", null);
        int tipoUsuario = sharedPreferences.getInt("tipo_usuario", -1);
        /*if (token == null || userId == null) {
            Toast.makeText(this, "Token o userId no disponibles", Toast.LENGTH_SHORT).show();
            return;
        }*/

        // Configurar Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://85rhgni7v5.execute-api.us-east-1.amazonaws.com")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiUser apiUser = retrofit.create(ApiUser.class);

        if (tipoUsuario == 2 && babyId != null) {
            // Llamar al endpoint para obtener la URL HLS
            Call<BroadcastBabyResponse> call = apiUser.broadcastBabyForCaregiver("Bearer " + token, userId, babyId);
            call.enqueue(new Callback<BroadcastBabyResponse>() {
                @Override
                public void onResponse(Call<BroadcastBabyResponse> call, Response<BroadcastBabyResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        BroadcastBabyResponse broadcastBabyResponse = response.body();
                        if (broadcastBabyResponse.isSuccessful()) {
                            String hlsUrl = broadcastBabyResponse.getMessage().getHlsUrl();
                            initializePlayer(hlsUrl);
                        } else {
                            Toast.makeText(VideoActivity.this, "Error en la respuesta de la API", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(VideoActivity.this, "Error al obtener datos del video", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<BroadcastBabyResponse> call, Throwable t) {
                    Toast.makeText(VideoActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
        else if (tipoUsuario == 1 && userId != null) {
            // Llamar al endpoint para obtener la URL HLS
            Call<BroadcastBabyResponse> call = apiUser.broadcastBaby("Bearer " + token, userId);
            call.enqueue(new Callback<BroadcastBabyResponse>() {
                @Override
                public void onResponse(Call<BroadcastBabyResponse> call, Response<BroadcastBabyResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        BroadcastBabyResponse broadcastBabyResponse = response.body();
                        if (broadcastBabyResponse.isSuccessful()) {
                            String hlsUrl = broadcastBabyResponse.getMessage().getHlsUrl();
                            initializePlayer(hlsUrl);
                        } else {
                            Toast.makeText(VideoActivity.this, "Error en la respuesta de la API", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(VideoActivity.this, "Error al obtener datos del video", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<BroadcastBabyResponse> call, Throwable t) {
                    Toast.makeText(VideoActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void initializePlayer(String hlsUrl) {
        PlayerView playerView = findViewById(R.id.player_view);
        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);

        MediaItem mediaItem = MediaItem.fromUri(Uri.parse(hlsUrl));
        player.setMediaItem(mediaItem);
        player.prepare();
        player.play();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (player != null) {
            player.release();
        }
    }
}
