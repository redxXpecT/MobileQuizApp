package com.example.mobilequizapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {

    private final Context context;
    private final List<Subject> subjectList;

    public SubjectAdapter(Context context, List<Subject> subjectList) {
        this.context = context;
        this.subjectList = subjectList;
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_subject_card, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        Subject subject = subjectList.get(position);
        holder.ivSubjectImage.setImageResource(subject.getImageResId());
        holder.tvSubjectName.setText(subject.getName());
        holder.tvSubjectTagline.setText(subject.getTagline());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, QuizActivity.class);
            intent.putExtra("SUBJECT_NAME", subject.getName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return subjectList.size();
    }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {
        ImageView ivSubjectImage;
        TextView tvSubjectName;
        TextView tvSubjectTagline;

        SubjectViewHolder(@NonNull View itemView) {
            super(itemView);
            ivSubjectImage = itemView.findViewById(R.id.ivSubjectImage);
            tvSubjectName = itemView.findViewById(R.id.tvSubjectName);
            tvSubjectTagline = itemView.findViewById(R.id.tvSubjectTagline);
        }
    }
}