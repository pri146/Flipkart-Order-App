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

public class MainActivity extends AppCompatActivity {

    // Views from activity_order_details.xml
    private RecyclerView rvItems;
    private TextView tvOrderId, tvOrderPlacedOn, tvOrderTotal, tvAddress;
    private TextView tvItemTotal, tvDelivery, tvDiscount, tvTotalPay;
    private Button btnDownloadInvoice, btnCancel;

    // In-memory list for the RecyclerView
    private final List<OrderItem> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // If you kept the layout name from my earlier message:
        setContentView(R.layout.activity_main);
        // If you renamed it to activity_main.xml, use:
        // setContentView(R.layout.activity_main);

        initViews();
        seedItems();          // add some example products
        setupRecycler();      // connect RecyclerView + adapter
        updateHeaderAndPrice();
        setupClicks();
    }

    private void initViews() {
        rvItems          = findViewById(R.id.rvItems);
        tvOrderId        = findViewById(R.id.tvOrderId);
        tvOrderPlacedOn  = findViewById(R.id.tvOrderPlacedOn);
        tvOrderTotal     = findViewById(R.id.tvOrderTotal);
        tvAddress        = findViewById(R.id.tvAddress);
        tvItemTotal      = findViewById(R.id.tvItemTotal);
        tvDelivery       = findViewById(R.id.tvDelivery);
        tvDiscount       = findViewById(R.id.tvDiscount);
        tvTotalPay       = findViewById(R.id.tvTotalPay);
        btnDownloadInvoice = findViewById(R.id.btnDownloadInvoice);
        btnCancel          = findViewById(R.id.btnCancel);
    }

    private void seedItems() {
        items.clear();
        // Replace image resource with your product drawables if you have them
        items.add(new OrderItem(
                "boAt Airdopes 141 Bluetooth Headset",
                "Black • 42H Playback",
                "₹1,199",
                R.mipmap.ic_launcher
        ));
        items.add(new OrderItem(
                "PUMA Running Shoes",
                "UK 8 • Blue",
                "₹1,800",
                R.mipmap.ic_launcher
        ));
    }

    private void setupRecycler() {
        rvItems.setLayoutManager(new LinearLayoutManager(this));
        rvItems.setAdapter(new OrderItem(items));
    }

    private void updateHeaderAndPrice() {
        // Header data — set real values from your backend if you have one
        tvOrderId.setText("Order ID: OD1234567890");
        tvOrderPlacedOn.setText("Placed on: 24 Aug 2025");
        tvAddress.setText(
                "Priyanka Gade\nShastri Nagar, Dombivli (W)\n" +
                        "Mumbai, Maharashtra 421202\n+91-98xxxxxx12"
        );

        // Compute totals from the item list (parsing the ₹ strings)
        int subtotal = 0;
        for (OrderItem it : items) {
            subtotal += parseRupees(it.getPrice()); // "₹1,199" -> 1199
        }
        int delivery = 0;   // make non-zero if needed
        int discount = 0;   // calculate as needed
        int total    = subtotal + delivery - discount;

        NumberFormat inr = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

        tvItemTotal.setText("Price (" + items.size() + " items): " + inr.format(subtotal));
        tvDelivery.setText("Delivery: " + (delivery == 0 ? "FREE" : inr.format(delivery)));
        tvDiscount.setText("Discount: -" + inr.format(discount));
        tvTotalPay.setText("Total Payable: " + inr.format(total));
        tvOrderTotal.setText("Total: " + inr.format(total));
    }

    // Helper: convert "₹1,199" → 1199 (int rupees)
    private int parseRupees(String priceLabel) {
        String digits = priceLabel.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return 0;
        try {
            return Integer.parseInt(digits);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void setupClicks() {
        btnDownloadInvoice.setOnClickListener(v ->
                Toast.makeText(this, "Download invoice clicked", Toast.LENGTH_SHORT).show()
        );

        btnCancel.setOnClickListener(v ->
                Toast.makeText(this, "Cancel order clicked", Toast.LENGTH_SHORT).show()
        );
    }
}
