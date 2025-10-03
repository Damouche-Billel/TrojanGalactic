package com.billeldamouche.trojangalactic.ui.tips;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.tips.Tip;
import com.billeldamouche.trojangalactic.tips.TipCategory;
import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter to display a list of survival tips.
 * Implements filtering by tip categories.
 */
public class TipAdapter extends RecyclerView.Adapter<TipAdapter.TipViewHolder> {
    private List<Tip> allTips;
    private List<Tip> filteredTips;

    // Constructor
    public TipAdapter(List<Tip> tips) {
        this.allTips = new ArrayList<>(tips);
        this.filteredTips = new ArrayList<>(tips);
    }

    // Filter tips by category
    public void filterByCategory(TipCategory category) {
        filteredTips.clear();
        if (category == null) {
            // Show all tips
            filteredTips.addAll(allTips);
        } else {
            // Filter by specific category
            for (Tip tip : allTips) {
                if (tip.getCategory() == category) {
                    filteredTips.add(tip);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void showAllTips() {
        filterByCategory(null);
    }

    // RecyclerView.Adapter methods
    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tip, parent, false);
        return new TipViewHolder(view);
    }

    // Bind data to ViewHolder
    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        Tip tip = filteredTips.get(position);
        holder.bind(tip);
    }

    // Get total item count
    @Override
    public int getItemCount() {
        return filteredTips.size();
    }

    // ViewHolder pattern for efficient view recycling
    static class TipViewHolder extends RecyclerView.ViewHolder {
        private TextView categoryTextView;
        private TextView titleTextView;
        private TextView contentTextView;
        private TextView priorityTextView;

        // Constructor
        public TipViewHolder(@NonNull View itemView) {
            super(itemView);
            categoryTextView = itemView.findViewById(R.id.tip_category);
            titleTextView = itemView.findViewById(R.id.tip_title);
            contentTextView = itemView.findViewById(R.id.tip_content);
            priorityTextView = itemView.findViewById(R.id.tip_priority);
        }

        // Bind tip data to views
        public void bind(Tip tip) {
            categoryTextView.setText(tip.getCategory().getDisplayName().toUpperCase());
            titleTextView.setText(tip.getTitle());
            contentTextView.setText(tip.getContent());
            priorityTextView.setText("PRIORITY: " + tip.getPriorityText());
        }
    }
}
