package com.example.textaudio;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.speech.tts.TextToSpeech;
import android.widget.EditText;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    Button btn;
    EditText txt;
    TextToSpeech t1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



       btn=findViewById(R.id.button);
       txt=findViewById(R.id.editTextTextMultiLine);
       t1=new TextToSpeech(this, new TextToSpeech.OnInitListener() {
           @Override
           public void onInit(int i) {
               if(i!=TextToSpeech.ERROR){
                   t1.setLanguage(Locale.UK);
               }
           }
       });
       btn.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               String text=txt.getText().toString();
               t1.speak(text,TextToSpeech.QUEUE_FLUSH,null);
           }
       });
    }
}