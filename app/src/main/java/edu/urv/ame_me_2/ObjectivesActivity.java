package edu.urv.ame_me_2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ObjectivesActivity extends AppCompatActivity {

    // PDF 2
    public String section_id = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        section_id = getIntent().getStringExtra("id");

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_objectives);

        Button btnExit = findViewById(R.id.btnExit);
        btnExit.setOnClickListener(v -> {
            Intent returnIntent = new Intent();
            returnIntent.putExtra("id", section_id);
            setResult(RESULT_OK, returnIntent);
            finish();
        });

        // PDF 3
        ImageView back = findViewById(R.id.background_objectives);

        if(section_id.equals("1")){
            back.setImageResource(R.drawable.back_health);
        }
        else if(section_id.equals("2")){
            back.setImageResource(R.drawable.back_work);
        }
        else{
            back.setImageResource(R.drawable.back_social);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}