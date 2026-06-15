package com.example.tourwise;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class AudioActivity extends AppCompatActivity {

    TextToSpeech tts;
    TextView sampleText;
    Spinner languageSpinner;
    Button playBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audio);

        sampleText = findViewById(R.id.sampleText);
        languageSpinner = findViewById(R.id.languageSpinner);
        playBtn = findViewById(R.id.playBtn);

        // LANGUAGES
        String[] languages = {"English", "Hindi", "Gujarati"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                languages
        );

        languageSpinner.setAdapter(adapter);

        // TTS INIT
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
            }
        });

        playBtn.setOnClickListener(v -> {

            String text = sampleText.getText().toString();
            String selected = languageSpinner.getSelectedItem().toString();

            Locale locale;

            switch (selected) {
                case "Hindi":
                    locale = new Locale("hi", "IN");
                    break;
                case "Gujarati":
                    locale = new Locale("gu", "IN");
                    break;
                default:
                    locale = Locale.ENGLISH;
            }

            tts.setLanguage(locale);
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        });
    }
}