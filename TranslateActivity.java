package com.example.tourwise;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.google.mlkit.nl.translate.Translation;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;

public class TranslateActivity extends AppCompatActivity {

    EditText inputText;
    TextView outputText;
    Spinner fromLang, toLang;
    Button translateBtn;

    String[] languages = {"English", "Hindi", "Gujarati"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_translate);

        inputText = findViewById(R.id.inputText);
        outputText = findViewById(R.id.outputText);
        fromLang = findViewById(R.id.fromLang);
        toLang = findViewById(R.id.toLang);
        translateBtn = findViewById(R.id.translateBtn);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                languages
        );

        fromLang.setAdapter(adapter);
        toLang.setAdapter(adapter);

        translateBtn.setOnClickListener(v -> {

            String text = inputText.getText().toString().trim();

            if (text.isEmpty()) {
                outputText.setText("Please enter text");
                return;
            }

            String source = fromLang.getSelectedItem().toString();
            String target = toLang.getSelectedItem().toString();

            if (source.equals(target)) {
                outputText.setText("Source and target cannot be same");
                return;
            }

            TranslatorOptions options =
                    new TranslatorOptions.Builder()
                            .setSourceLanguage(getLangCode(source))
                            .setTargetLanguage(getLangCode(target))
                            .build();

            Translator translator = Translation.getClient(options);

            translator.downloadModelIfNeeded()
                    .addOnSuccessListener(unused -> translator.translate(text)
                            .addOnSuccessListener(result ->
                                    outputText.setText(result)
                            )
                    );
        });
    }

    private String getLangCode(String lang) {
        switch (lang) {
            case "Hindi":
                return TranslateLanguage.HINDI;
            case "Gujarati":
                return TranslateLanguage.GUJARATI;
            default:
                return TranslateLanguage.ENGLISH;
        }
    }
}