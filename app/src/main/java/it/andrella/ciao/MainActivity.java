package it.andrella.ciao;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

/** Schermata unica: la scritta "ciao" al centro. Toccandola fa un piccolo salto. */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int arancione = Color.parseColor("#FF5A3C");
        getWindow().setStatusBarColor(arancione);
        getWindow().setNavigationBarColor(arancione);

        TextView testo = new TextView(this);
        testo.setText("ciao");
        testo.setTextSize(96);
        testo.setTypeface(Typeface.DEFAULT_BOLD);
        testo.setTextColor(Color.parseColor("#FFFAF5"));
        testo.setBackgroundColor(arancione);
        testo.setGravity(Gravity.CENTER);

        testo.setOnClickListener(v -> v.animate()
                .scaleX(1.2f).scaleY(1.2f).rotation(-6f).setDuration(150)
                .withEndAction(() -> v.animate()
                        .scaleX(1f).scaleY(1f).rotation(0f).setDuration(200)));

        setContentView(testo);
    }
}
