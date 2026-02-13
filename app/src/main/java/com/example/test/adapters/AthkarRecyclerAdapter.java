package com.example.test.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test.R;
import com.example.test.models.Category;

import java.util.ArrayList;

public class AthkarRecyclerAdapter extends RecyclerView.Adapter<AthkarRecyclerAdapter.ViewHolderClass> {

    ArrayList<Category> categoryArrayList;
    Activity activity;

    // Listener مثل OnItemClickListener
    private OnItemClickListener onItemClickListener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    public AthkarRecyclerAdapter(ArrayList<Category> categoryArrayList, Activity activity) {
        this.categoryArrayList = categoryArrayList;
        this.activity = activity;
    }

    @NonNull
    @Override
    public ViewHolderClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viewItem = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.athkar_card_design, parent, false);
        return new ViewHolderClass(viewItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderClass holder, int position) {
        holder.card_title.setText(categoryArrayList.get(position).getName());
        holder.ahtkar_img.setImageResource(categoryArrayList.get(position).getIconRes());
    }

    @Override
    public int getItemCount() {
        return categoryArrayList.size();
    }

    public class ViewHolderClass extends RecyclerView.ViewHolder {

        ImageView ahtkar_img;
        TextView card_title;

        public ViewHolderClass(@NonNull View itemView) {
            super(itemView);

            ahtkar_img = itemView.findViewById(R.id.iv_icon);
            card_title = itemView.findViewById(R.id.tv_cardtitle);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (onItemClickListener != null && pos != RecyclerView.NO_POSITION) {
                    onItemClickListener.onItemClick(pos);
                }
            });
        }
    }
}
