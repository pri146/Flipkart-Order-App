package com.view.flipkartorderui;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrderItem extends RecyclerView.Adapter {
        private String title;
        private String subtitle;
        private String price;
        private int imageRes;

        public OrderItem(String title, String subtitle, String price, int imageRes) {
            this.title = title;
            this.subtitle = subtitle;
            this.price = price;
            this.imageRes = imageRes;
        }

        public OrderItem(List<OrderItem> items) {
        }

        public String getTitle() { return title; }
        public String getSubtitle() { return subtitle; }
        public String getPrice() { return price; }
        public int getImageRes() { return imageRes; }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }
}

