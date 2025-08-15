package com.v2v.shopping_listapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> list = new ArrayList<>();
    ListView listview;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        listview = findViewById(R.id.listview);


        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);
        listview.setAdapter(adapter);


        registerForContextMenu(listview);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu m) {
        getMenuInflater().inflate(R.menu.main_menu, m);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem m) {
        if (m.getItemId() == R.id.add) {
            EditText et = new EditText(this);
            new AlertDialog.Builder(this)
                    .setTitle("Add Item")
                    .setMessage("Enter Item Name:")
                    .setView(et)
                    .setPositiveButton("Add", (dialog, which) -> {
                        String item = et.getText().toString().trim();
                        if (!item.isEmpty()) {
                            list.add(item);
                            adapter.notifyDataSetChanged();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        }

        if (m.getItemId() == R.id.clear) {
            new AlertDialog.Builder(this)
                    .setMessage("Are you sure you want to Clear all List?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        list.clear();
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();
        }

        if (m.getItemId() == R.id.about) {
            new AlertDialog.Builder(this)
                    .setTitle("About")
                    .setMessage("Shopping List v1.0\nDeveloped by Anushka Dhumal")
                    .setPositiveButton("OK", null)
                    .show();
        }

        return true;
    }


    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Select Action");
        menu.add(0, v.getId(), 0, "Remove Item");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position = info.position;
        String selectedItem = list.get(position);

        if (item.getTitle().equals("Remove Item")) {
            new AlertDialog.Builder(this)
                    .setTitle("Confirm Removal")
                    .setMessage("Are you sure you want to remove \"" + selectedItem + "\"?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        list.remove(position);
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("No", null)
                    .show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}
