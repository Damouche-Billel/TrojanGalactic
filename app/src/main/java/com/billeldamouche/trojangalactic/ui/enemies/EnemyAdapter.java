package com.billeldamouche.trojangalactic.ui.enemies;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.billeldamouche.trojangalactic.R;
import com.billeldamouche.trojangalactic.enemies.Enemy;
import java.util.List;

public class EnemyAdapter extends RecyclerView.Adapter<EnemyAdapter.EnemyViewHolder> {
    private List<Enemy> enemies;
    private OnEnemyClickListener clickListener;

    public interface OnEnemyClickListener {
        void onEnemyClick(Enemy enemy);
    }

    public EnemyAdapter(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    public void setOnEnemyClickListener(OnEnemyClickListener listener) {
        this.clickListener = listener;
    }

    @NonNull
    @Override
    public EnemyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_enemy, parent, false);
        return new EnemyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EnemyViewHolder holder, int position) {
        Enemy enemy = enemies.get(position);
        holder.bind(enemy, clickListener);
    }

    @Override
    public int getItemCount() {
        return enemies.size();
    }

    static class EnemyViewHolder extends RecyclerView.ViewHolder {
        private ImageView enemyIcon;
        private TextView nameTextView;
        private TextView briefDescriptionTextView;

        public EnemyViewHolder(@NonNull View itemView) {
            super(itemView);
            enemyIcon = itemView.findViewById(R.id.enemy_icon);
            nameTextView = itemView.findViewById(R.id.enemy_name);
            briefDescriptionTextView = itemView.findViewById(R.id.enemy_brief_description);
        }

        public void bind(Enemy enemy, OnEnemyClickListener clickListener) {
            enemyIcon.setImageResource(enemy.getIconResource());
            nameTextView.setText(enemy.getName());
            briefDescriptionTextView.setText(enemy.getBriefDescription());

            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onEnemyClick(enemy);
                }
            });
        }
    }
}
