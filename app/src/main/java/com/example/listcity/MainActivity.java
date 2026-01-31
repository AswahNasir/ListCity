package com.example.listcity;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Declare UI components
    private ListView cityListView;
    private ArrayAdapter<String> cityAdapter;
    private ArrayList<String> cityList;
    private Button addCityButton;
    private Button deleteCityButton;
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        cityListView = findViewById(R.id.city_listview);
        addCityButton = findViewById(R.id.add_city_button);
        deleteCityButton = findViewById(R.id.delete_city_button);

        // Initialize city list with initial data
        cityList = new ArrayList<>();
        cityList.add("Edmonton");
        cityList.add("Montréal");

        // Create and set adapter
        cityAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_activated_1, cityList);
        cityListView.setAdapter(cityAdapter);

        // Set up ListView item click listener
        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            cityListView.setItemChecked(position, true);
        });

        // Set up Add City button click listener
        addCityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddCityDialog();
            }
        });

        // Set up Delete City button click listener
        deleteCityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteSelectedCity();
            }
        });
    }

    /**
     * Show dialog to add a new city
     */
    private void showAddCityDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add City");

        // Create input field
        final EditText input = new EditText(this);
        input.setHint("Enter city name");
        builder.setView(input);

        // Set up the buttons
        builder.setPositiveButton("CONFIRM", (dialog, which) -> {
            String cityName = input.getText().toString().trim();
            if (!cityName.isEmpty()) {
                cityList.add(cityName);
                cityAdapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this,
                        cityName + " added", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this,
                        "City name cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("CANCEL", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    /**
     * Delete the selected city from the list
     */
    private void deleteSelectedCity() {
        if (selectedPosition >= 0 && selectedPosition < cityList.size()) {
            String cityName = cityList.get(selectedPosition);
            cityList.remove(selectedPosition);
            cityAdapter.notifyDataSetChanged();
            Toast.makeText(this, cityName + " deleted",
                    Toast.LENGTH_SHORT).show();
            selectedPosition = -1;
            cityListView.clearChoices();
        } else {
            Toast.makeText(this, "Please select a city first",
                    Toast.LENGTH_SHORT).show();
        }
    }
}