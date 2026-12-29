package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.Holder> {

    private final List<AndroidVersion> list;

    public VersionAdapter(List<AndroidVersion> list) {
        this.list = list;
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView logo;
        TextView name, version;

        Holder(View v) {
            super(v);
            logo = v.findViewById(R.id.imgLogo);
            name = v.findViewById(R.id.txtName);
            version = v.findViewById(R.id.txtVersion);
        }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_version, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        AndroidVersion item = list.get(position);
        h.logo.setImageResource(item.imageResId);
        h.name.setText(item.codeName);
        h.version.setText(item.version);

        int color = position % 2 == 0 ? R.color.row_even : R.color.row_odd;
        ((CardView) h.itemView).setCardBackgroundColor(
                ContextCompat.getColor(h.itemView.getContext(), color));

        h.itemView.setOnClickListener(v -> Toast.makeText(v.getContext(),
                "You selected: " + item.codeName + " (" + item.version + ")",
                Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}