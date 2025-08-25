package com.view.flipkartorderui;



import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OrderAdapter extends AppCompatActivity {
    private RecyclerView rvItems;
    private TextView tvOrderId, tvOrderPlacedOn, tvOrderTotal, tvAddress;
    private TextView tvItemTotal, tvDelivery, tvDiscount, tvTotalPay;
    private Button btnDownloadInvoice, btnCancel;

    private final List<OrderItem> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // main screen layout

        initViews();
        seedItems();
        setupRecycler();
        updateHeaderAndPrice();
        setupClicks();
    }

    private void initViews() {
        rvItems = findViewById(R.id.rvItems);
        tvOrderId = findViewById(R.id.tvOrderId);
        tvOrderPlacedOn = findViewById(R.id.tvOrderPlacedOn);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);
        tvAddress = findViewById(R.id.tvAddress);
        tvItemTotal = findViewById(R.id.tvItemTotal);
        tvDelivery = findViewById(R.id.tvDelivery);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvTotalPay = findViewById(R.id.tvTotalPay);
        btnDownloadInvoice = findViewById(R.id.btnDownloadInvoice);
        btnCancel = findViewById(R.id.btnCancel);
    }

    private void seedItems() {
        items.add(new OrderItem("boAt Airdopes 141", "Bluetooth Headset • Black", "₹1,199", R.mipmap.ic_launcher));
        items.add(new OrderItem("PUMA Shoes", "Running • UK 8 • Blue", "₹1,800", R.mipmap.ic_launcher));
    }

    private void setupRecycler() {
        rvItems.setLayoutManager(new LinearLayoutManager(this));
        rvItems.setAdapter(new OrderItem(items));
    }

    private void updateHeaderAndPrice() {
        tvOrderId.setText("Order ID: OD1234567890");
        tvOrderPlacedOn.setText("Placed on: 26 Aug 2025");
        tvAddress.setText("Peeu Gade\nDombivli West, Maharashtra\n+91-98xxxxxx12");

        int subtotal = 0;
        for (OrderItem it : items) {
            subtotal += parseRupees(it.getPrice());
        }
        int delivery = 0;
        int discount = 0;
        int total = subtotal + delivery - discount;

        NumberFormat inr = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

        tvItemTotal.setText("Price (" + items.size() + " items): " + inr.format(subtotal));
        tvDelivery.setText("Delivery: Free");
        tvDiscount.setText("Discount: -" + inr.format(discount));
        tvTotalPay.setText("Total Payable: " + inr.format(total));
        tvOrderTotal.setText("Total: " + inr.format(total));
    }

    private int parseRupees(String label) {
        String digits = label.replaceAll("[^0-9]", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    private void setupClicks() {
        btnDownloadInvoice.setOnClickListener(v ->
                Toast.makeText(this, "Download Invoice Clicked", Toast.LENGTH_SHORT).show()
        );
        btnCancel.setOnClickListener(v ->
                Toast.makeText(this, "Cancel Order Clicked", Toast.LENGTH_SHORT).show()
        );
    }
}
