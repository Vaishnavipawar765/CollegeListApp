package com.example.collegelistapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CollegeAdapter extends RecyclerView.Adapter<CollegeAdapter.CollegeViewHolder> {
    Context context;
    List<College> list;
    public CollegeAdapter(Context c, List<College> l){
        this.context = c;
        this. list = l;
    }
    @NonNull
    @Override
    public CollegeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.college_item,parent,false);
        return  new CollegeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CollegeViewHolder holder, int position) {
        College college = list.get(position);
        holder.name.setText(college.getName());
        holder.location.setText(college.getLocation());
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, college.getName() + " - " + college.getLocation(), Toast.LENGTH_SHORT).show();
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class CollegeViewHolder extends RecyclerView.ViewHolder{
      TextView name,location;
        public CollegeViewHolder(@NonNull View itemView) {
            super(itemView);
            name =itemView.findViewById(R.id.collegeName);
            location = itemView.findViewById(R.id.collegeLocation);
        }
    }

}
