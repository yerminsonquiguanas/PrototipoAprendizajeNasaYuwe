package com.example.prototipo2;

import android.content.Intent;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.LinearLayout;

public class Meses extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    //IDs de todas las cards
    private final int[] todasLasCards = {
            R.id.cardEnero,    R.id.cardFebrero,   R.id.cardMarzo,
            R.id.cardAbril,    R.id.cardMayo,       R.id.cardJunio,
            R.id.cardJulio,    R.id.cardAgosto,     R.id.cardSeptiembre,
            R.id.cardOctubre,  R.id.cardNoviembre,  R.id.cardDiciembre
    };

    //Colores de fondo originales de cada card
    private final int[] coloresFondo = {
            0xFFC8E6C9, 0xFFC8E6C9, 0xFFC8E6C9,  // Ene, Feb, Mar
            0xFFA5D6A7, 0xFFA5D6A7, 0xFFA5D6A7,  // Abr, May, Jun
            0xFFC8E6C9, 0xFFC8E6C9, 0xFFC8E6C9,  // Jul, Ago, Sep
            0xFFA5D6A7, 0xFFA5D6A7, 0xFF2E7D32   // Oct, Nov, Dic
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meses);
    }

    //  Métodos llamados desde android:onClick en el XML

    public void selEnero(View v)      { resaltarCard(R.id.cardEnero);      reproducirAudio("mes_enero");      }
    public void selFebrero(View v)    { resaltarCard(R.id.cardFebrero);    reproducirAudio("mes_febrero");    }
    public void selMarzo(View v)      { resaltarCard(R.id.cardMarzo);      reproducirAudio("mes_marzo");      }
    public void selAbril(View v)      { resaltarCard(R.id.cardAbril);      reproducirAudio("mes_abril");      }
    public void selMayo(View v)       { resaltarCard(R.id.cardMayo);       reproducirAudio("mes_mayo");       }
    public void selJunio(View v)      { resaltarCard(R.id.cardJunio);      reproducirAudio("mes_junio");      }
    public void selJulio(View v)      { resaltarCard(R.id.cardJulio);      reproducirAudio("mes_julio");      }
    public void selAgosto(View v)     { resaltarCard(R.id.cardAgosto);     reproducirAudio("mes_agosto");     }
    public void selSeptiembre(View v) { resaltarCard(R.id.cardSeptiembre); reproducirAudio("mes_septiembre"); }
    public void selOctubre(View v)    { resaltarCard(R.id.cardOctubre);    reproducirAudio("mes_octubre");    }
    public void selNoviembre(View v)  { resaltarCard(R.id.cardNoviembre);  reproducirAudio("mes_noviembre");  }
    public void selDiciembre(View v)  { resaltarCard(R.id.cardDiciembre);  reproducirAudio("mes_diciembre");  }

    //  Resalta la card tocada y restaura el color de las demás
    private void resaltarCard(int idActiva) {
        for (int i = 0; i < todasLasCards.length; i++) {
            LinearLayout card = (LinearLayout) findViewById(todasLasCards[i]);
            if (card == null) continue;
            if (todasLasCards[i] == idActiva) {
                card.setBackgroundColor(0xFF1B5E20); // verde oscuro = seleccionada
            } else {
                card.setBackgroundColor(coloresFondo[i]); // color original
            }
        }
    }

    //  Reproduce audio desde res/raw/
    //  Archivos: mes_enero.mp3, mes_febrero.mp3 ... mes_diciembre.mp3
    private void reproducirAudio(String rawNombre) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
            int resId = getResources().getIdentifier(rawNombre, "raw", getPackageName());
            if (resId != 0) {
                mediaPlayer = MediaPlayer.create(this, resId);
                if (mediaPlayer != null) {
                    mediaPlayer.setOnCompletionListener(mp -> {
                        mp.release();
                        mediaPlayer = null;
                    });
                    mediaPlayer.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  Navegación
    public void Vomenu(View view) { onBackPressed(); }
    public void VMenu(View view)  {
        Intent intent = new Intent(this, MenuPrincipal.class);
        startActivity(intent);
    }
    public void Cerrar(View view) { finishAffinity(); }

    //  Liberar recursos
    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }

    @Override
    protected void onPause() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        super.onPause();
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            ocultarSistema();
        }
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        ocultarSistema();
    }

    private void ocultarSistema() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
        );
    }
}