package com.example.quick_fix;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class State extends AppCompatActivity {
    Button btnStaet;
    DatabaseHelperA databaseHelperA;
    EditText textid, textstate;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_state);

        // Initialize UI components
        btnStaet = findViewById(R.id.btnState);
        textid = findViewById(R.id.textId);
        textstate = findViewById(R.id.textState);

        // Initialize database helper
        databaseHelperA = new DatabaseHelperA(this);

        btnStaet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = textid.getText().toString().trim();
                String stateStr = textstate.getText().toString().trim();

                if (idStr.isEmpty() || stateStr.isEmpty()) {
                    Toast.makeText(State.this, "Please fill both fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    int id = Integer.parseInt(idStr);
                    boolean success = databaseHelperA.updateState(id, stateStr);

                    if (success) {
                        Toast.makeText(State.this, "State updated successfully", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(State.this, "Update failed: ID not found", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(State.this, "Invalid ID", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
