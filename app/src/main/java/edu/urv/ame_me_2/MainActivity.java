package edu.urv.ame_me_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import model.*;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_main);

        /* PDF 1 */

        Button btnLogin = findViewById(R.id.btnLogin);
        EditText editUserName = findViewById(R.id.editUserName);
        EditText editPassword = findViewById(R.id.editPassword);

        btnLogin.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String userName = editUserName.getText().toString();
                String password = editPassword.getText().toString();

                if ( ! userName.equals(getString(R.string.username_default)) || ! password.equals(getString(R.string.password_default))) {
                    Toast.makeText(MainActivity.this, R.string.login_error_message, Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(MainActivity.this, SectionsActivity.class);
                    startActivity(intent);
                }
            }
        });

        /* PDF 2 */
        DataSource data = DataSourceFactory.getDataSource(DataSource.DataSourceType.HARDCODED);
        data.loadModel();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}