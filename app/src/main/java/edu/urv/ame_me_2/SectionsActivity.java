package edu.urv.ame_me_2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import model.DataSource;

public class SectionsActivity extends AppCompatActivity {

    // PDF 2
    private ActivityResultLauncher<Intent> activityResultLauncher;

    public void OpenObjectives(String section_id) {
        Intent intent = new Intent(this, ObjectivesActivity.class);
        intent.putExtra("id", section_id);
        activityResultLauncher.launch(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_sections);

        // Register the launcher for result handling
        activityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    // Retrieve the returned 'value' from the Intent
                    String section_id = result.getData().getStringExtra("id");

                    double level = DataSource.getInstance().Recalculate(section_id);

                    FragmentManager fragmentManager = getSupportFragmentManager();
                    SectionsFragment myFragment = (SectionsFragment)
                            fragmentManager.findFragmentById(R.id.fragmentContainerView);

                    myFragment.mAdapter.notifyDataSetChanged();
                }
            }
        );

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}