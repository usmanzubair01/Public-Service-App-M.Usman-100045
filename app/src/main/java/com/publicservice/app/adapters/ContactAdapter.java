package com.publicservice.app.adapters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.publicservice.app.R;
import com.publicservice.app.models.ContactItem;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {

    private final Context           context;
    private final List<ContactItem> items;
    private final int               indexBgColor;   // circle colour per screen

    public ContactAdapter(Context context, List<ContactItem> items, int indexBgColor) {
        this.context      = context;
        this.items        = items;
        this.indexBgColor = indexBgColor;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_contact, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ContactItem item = items.get(position);

        holder.tvIndex.setText(String.valueOf(position + 1));
        holder.tvIndex.getBackground().setTint(indexBgColor);
        holder.tvName.setText(item.getName());
        holder.tvSubtitle.setText(item.getSubtitle());
        holder.tvPhone.setText(item.getPhone());
        holder.tvPhone.setTextColor(indexBgColor);

        View.OnClickListener dialListener = v -> dial(item.getRawPhone());
        holder.tvPhone.setOnClickListener(dialListener);
        holder.btnCall.setOnClickListener(dialListener);
        holder.btnCall.getBackground().setTint(indexBgColor);
    }

    @Override
    public int getItemCount() { return items.size(); }

    private void dial(String raw) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + raw));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            Toast.makeText(context, "No phone app found", Toast.LENGTH_SHORT).show();
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView    tvIndex, tvName, tvSubtitle, tvPhone;
        ImageButton btnCall;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIndex    = itemView.findViewById(R.id.tv_index);
            tvName     = itemView.findViewById(R.id.tv_name);
            tvSubtitle = itemView.findViewById(R.id.tv_subtitle);
            tvPhone    = itemView.findViewById(R.id.tv_phone);
            btnCall    = itemView.findViewById(R.id.btn_call);
        }
    }
}
