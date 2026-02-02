package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DessertAdapter adapter;
    private List<Dessert> dessertList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dessertList = new ArrayList<>();
        dessertList.add(new Dessert("Chocolate Cake", "Rich, moist chocolate layers with creamy frosting", "₱250", R.drawable.chocolate_cake));
        dessertList.add(new Dessert("Mango Float", "Layers of graham crackers, cream, and fresh mangoes", "₱180", R.drawable.mango_float));
        dessertList.add(new Dessert("Leche Flan", "Silky smooth caramel custard with rich flavor", "₱150", R.drawable.leche_flan));
        dessertList.add(new Dessert("Brownies", "Fudgy chocolate brownies with a crispy top", "₱120", R.drawable.brownies));
        dessertList.add(new Dessert("Halo-Halo", "Filipino shaved ice with mixed fruits and beans", "₱220", R.drawable.halo_halo));

        adapter = new DessertAdapter(dessertList);
        recyclerView.setAdapter(adapter);
    }

    class Dessert {
        String name;
        String description;
        String price;
        int imageResId;

        public Dessert(String name, String description, String price, int imageResId) {
            this.name = name;
            this.description = description;
            this.price = price;
            this.imageResId = imageResId;
        }
    }

    class DessertAdapter extends RecyclerView.Adapter<DessertAdapter.DessertViewHolder> {

        private List<Dessert> desserts;

        public DessertAdapter(List<Dessert> desserts) {
            this.desserts = desserts;
        }

        @Override
        public DessertViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dessert, parent, false);
            return new DessertViewHolder(view);
        }

        @Override
        public void onBindViewHolder(DessertViewHolder holder, int position) {
            Dessert dessert = desserts.get(position);
            holder.nameTextView.setText(dessert.name);
            holder.descriptionTextView.setText(dessert.description);
            holder.priceTextView.setText(dessert.price);
            holder.imageView.setImageResource(dessert.imageResId);
        }

        @Override
        public int getItemCount() {
            return desserts.size();
        }

        class DessertViewHolder extends RecyclerView.ViewHolder {
            ImageView imageView;
            TextView nameTextView;
            TextView descriptionTextView;
            TextView priceTextView;

            public DessertViewHolder(View itemView) {
                super(itemView);
                imageView = itemView.findViewById(R.id.dessertImage);
                nameTextView = itemView.findViewById(R.id.dessertName);
                descriptionTextView = itemView.findViewById(R.id.dessertDescription);
                priceTextView = itemView.findViewById(R.id.dessertPrice);
            }
        }
    }
}