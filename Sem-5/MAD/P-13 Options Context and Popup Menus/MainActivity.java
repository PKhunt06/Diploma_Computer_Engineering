// P-13 Develop Android applications to demonstrate user interaction with the application using Options Menu, Context Menu, and Popup Menu.


package com.example.p_13;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView contextMenuTextView;
    public Button popupMenuButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contextMenuTextView =
                findViewById(R.id.context_menu_text_view);

        popupMenuButton =
                findViewById(R.id.popup_menu_button);

        // Register the TextView for a context menu
        registerForContextMenu(contextMenuTextView);

        // Setup the Popup Menu button click listener
        popupMenuButton.setOnClickListener(this::showPopupMenu);
    }

    // Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.optionsmenu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_settings) {
            showToast("Settings selected!");
            return true;

        } else if (id == R.id.action_about) {
            showToast("About selected!");
            return true;

        } else if (id == R.id.action_exit) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Context Menu
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo
    ) {
        super.onCreateContextMenu(menu, v, menuInfo);

        if (v.getId() == R.id.context_menu_text_view) {
            getMenuInflater().inflate(R.menu.contextmenu, menu);
            menu.setHeaderTitle("Choose an action");
        }
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.context_edit) {
            showToast("Editing TextView");
            return true;

        } else if (item.getItemId() == R.id.context_delete) {
            showToast("Deleting TextView content");
            contextMenuTextView.setText("");
            return true;

        } else if (item.getItemId() == R.id.context_copy) {
            showToast("Copying TextView content");
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Popup Menu
    private void showPopupMenu(View view) {

        PopupMenu popup = new PopupMenu(this, view);

        popup.getMenuInflater().inflate(
                R.menu.popupmenu,
                popup.getMenu()
        );

        popup.setOnMenuItemClickListener(item -> {

            int id = item.getItemId();

            if (id == R.id.popup_share) {
                showToast("Share selected!");
                return true;

            } else if (id == R.id.popup_save) {
                showToast("Save selected!");
                return true;

            } else if (id == R.id.popup_info) {
                showToast("Info selected!");
                return true;
            }

            return false;
        });

        popup.show();
    }

    // Toast Message
    private void showToast(String message) {
        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }
}
