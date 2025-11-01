package com.example.listdialog;

import android.app.Dialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements OnItemClickListener {

    Button showDialogBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        showDialogBtn = findViewById(R.id.showDialogBtn);
        showDialogBtn.setOnClickListener(v -> showGridDialog());
    }

    private void showGridDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_grid);
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        RecyclerView recyclerView = dialog.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 50)); // ۵۰ ستون

        ArrayList<String> items = new ArrayList<>();
        for (int i = 1; i <= 2500; i++) {
            items.add("آیتم " + i);
        }

        RecyclerView.Adapter adapter = new RecyclerView.Adapter() {
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                View view = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_cell, parent, false);
                return new RecyclerView.ViewHolder(view) {};
            }

            @Override
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                TextView textView = holder.itemView.findViewById(R.id.cellText);
                String text = items.get(position);
                textView.setText(text);

                textView.setOnClickListener(v -> onItemClicked(text));
            }

            @Override
            public int getItemCount() {
                return items.size();
            }
        };

        recyclerView.setAdapter(adapter);
        dialog.show();
    }

    @Override
    public void onItemClicked(String text) {
        Toast.makeText(this, "کلیک شد: " + text, Toast.LENGTH_SHORT).show();
    }
}
