package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Views
    EditText etName, etRollNumber, etGrade;
    Button btnAdd;
    RecyclerView recyclerView;
    TextView tvCount;

    // Data
    List<Student> studentList;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link views to variables
        etName       = findViewById(R.id.etName);
        etRollNumber = findViewById(R.id.etRollNumber);
        etGrade      = findViewById(R.id.etGrade);
        btnAdd       = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerView);
        tvCount      = findViewById(R.id.tvCount);

        // Setup list and adapter
        studentList = new ArrayList<>();
        adapter = new StudentAdapter(studentList);

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Add button click
        btnAdd.setOnClickListener(v -> addStudent());
    }

    private void addStudent() {
        String name  = etName.getText().toString().trim();
        String roll  = etRollNumber.getText().toString().trim();
        String grade = etGrade.getText().toString().trim();

        // Validation — all fields must be filled
        if (name.isEmpty() || roll.isEmpty() || grade.isEmpty()) {
            Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Add to list and refresh RecyclerView
        studentList.add(new Student(name, roll, grade));
        adapter.notifyItemInserted(studentList.size() - 1);

        // Update student count
        tvCount.setText("Students: " + studentList.size());

        // Clear the input fields
        etName.setText("");
        etRollNumber.setText("");
        etGrade.setText("");

        Toast.makeText(this, name + " added!", Toast.LENGTH_SHORT).show();
    }
}