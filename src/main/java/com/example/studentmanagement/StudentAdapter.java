package com.example.studentmanagement;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<Student> studentList;

    // Constructor
    public StudentAdapter(List<Student> studentList) {
        this.studentList = studentList;
    }

    // Step 1: Create the card view
    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    // Step 2: Fill card with student data
    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);

        holder.tvName.setText(student.getName());
        holder.tvRollNumber.setText("Roll No: " + student.getRollNumber());
        holder.tvGrade.setText("Grade: " + student.getGrade());

        // Delete button
        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            studentList.remove(pos);
            notifyItemRemoved(pos);
        });
    }

    // Step 3: Total number of students
    @Override
    public int getItemCount() {
        return studentList.size();
    }

    // Step 4: ViewHolder — holds all views in one card
    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRollNumber, tvGrade;
        ImageButton btnDelete;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName       = itemView.findViewById(R.id.tvName);
            tvRollNumber = itemView.findViewById(R.id.tvRollNumber);
            tvGrade      = itemView.findViewById(R.id.tvGrade);
            btnDelete    = itemView.findViewById(R.id.btnDelete);
        }
    }
}
