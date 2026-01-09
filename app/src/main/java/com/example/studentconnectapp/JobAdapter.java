package com.example.studentconnectapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.ViewHolder> {

    List<JobModel> list;
    Context context;
    public JobAdapter(List<JobModel> list,Context context){
        this.list=list;
        this.context=context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_job,parent,false);
        return new ViewHolder(v);
    }

    public void onBindViewHolder(@NonNull ViewHolder holder,int position){
        JobModel job=list.get(position);

        holder.tvTitle.setText(job.getTitle());
        holder.tvCompany.setText(job.getCompany());
        holder.tvLocation.setText(job.getLocation());
        holder.tvStipend.setText(job.getStipend());

        holder.itemView.setOnClickListener(v -> {
            Intent intent=new Intent(context, JobDetailActivity.class);
            intent.putExtra("job",job);
            context.startActivity(intent);
        });

        holder.itemView.setOnClickListener(v -> {
            Intent intent=new Intent(v.getContext(), JobDetailActivity.class);
            intent.putExtra("job_id",job.getId());
            v.getContext().startActivity(intent);
        });
    }
    public int getItemCount(){
        return list==null ? 0 : list.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvTitle,tvCompany,tvLocation,tvStipend;

        ViewHolder(View itemView){
            super(itemView);
            tvTitle=itemView.findViewById(R.id.tvTitle);
            tvCompany=itemView.findViewById(R.id.tvCompany);
            tvLocation=itemView.findViewById(R.id.tvLocation);
            tvStipend=itemView.findViewById(R.id.tvStipend);
        }
    }
}

