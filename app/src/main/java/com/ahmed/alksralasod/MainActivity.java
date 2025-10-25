package com.ahmed.alksralasod;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputText;
    private AppCompatButton btnSpeak, btnShareAudio, btnResetSpeakEasy;
    private CardView resultCardSpeakEasy;
    private TextView textResultSpeakEasy;
    private TextToSpeech tts;
    private String lastSpokenText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputText = findViewById(R.id.inputText);
        btnSpeak = findViewById(R.id.btnSpeak);
        btnShareAudio = findViewById(R.id.btnShareAudio);
        btnResetSpeakEasy = findViewById(R.id.btnResetSpeakEasy);
        resultCardSpeakEasy = findViewById(R.id.resultCardSpeakEasy);
        textResultSpeakEasy = findViewById(R.id.textResultSpeakEasy);

        // Initialize TextToSpeech
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.getDefault());
            }
        });

        btnSpeak.setOnClickListener(v -> speakText());
        btnResetSpeakEasy.setOnClickListener(v -> resetAll());
        btnShareAudio.setOnClickListener(v -> shareText());

    }

    private void speakText() {
        String text = inputText.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            inputText.setError("Please enter text to speak");
            return;
        }

        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "SpeakEasyTTS");
        lastSpokenText = text;
        textResultSpeakEasy.setText("Audio playback started");
        resultCardSpeakEasy.setVisibility(View.VISIBLE);
    }

    private void resetAll() {
        inputText.setText("");
        inputText.setError(null);
        resultCardSpeakEasy.setVisibility(View.GONE);
        textResultSpeakEasy.setText("");
        lastSpokenText = "";
    }

    private void shareText() {
        String text = inputText.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            inputText.setError("Please enter text to share");
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(shareIntent, "Share Text"));
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}