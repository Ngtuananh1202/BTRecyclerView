package com.example.btrecyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.CustomViewHolder> {

    private List<MyModel> list;
    private SelectListener listener;

    public CustomAdapter(List<MyModel> list, SelectListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new CustomViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_my_model, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull CustomViewHolder holder, int position) {
        MyModel model = list.get(position);
        holder.tvName.setText(model.getName());
        holder.tvNumber.setText(String.valueOf(model.getNumber()));
        holder.tvStatus.setText(model.getStatus());

        if (model.getAvatarResId() != 0) {
            holder.ivAvatar.setImageResource(model.getAvatarResId());
            // Xóa padding và set scaleType cho ảnh thật (để ảnh fill View)
            holder.ivAvatar.setPadding(0, 0, 0, 0);
            holder.ivAvatar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            holder.ivAvatar.setImageResource(R.drawable.ic_person_24);
            // Đặt lại padding và scaleType cho icon mặc định
            holder.ivAvatar.setPadding(8, 8, 8, 8);
            holder.ivAvatar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onItemClicked(list.get(holder.getAdapterPosition()));
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class CustomViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvNumber, tvStatus;
        ImageView ivAvatar;
        CardView cardView;

        public CustomViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvNumber = itemView.findViewById(R.id.tv_number);
            tvStatus = itemView.findViewById(R.id.tv_status);
            ivAvatar = itemView.findViewById(R.id.iv_avatar);
            cardView = itemView.findViewById(R.id.main_container);
        }
    }
}