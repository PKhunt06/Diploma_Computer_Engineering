// P-12 Develop code to manage permissions using the Manifest file and runtime permissions from Activity, and toggle the state of Wi-Fi and Bluetooth.


package com.example.p_12;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_CODE = 100;

    private WifiManager wifiManager;
    private BluetoothAdapter bluetoothAdapter;

    private Switch switchBluetooth;
    private Switch switchWifi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switchBluetooth = findViewById(R.id.switch2);
        switchWifi = findViewById(R.id.switch4);

        wifiManager = (WifiManager)
                getApplicationContext().getSystemService(WIFI_SERVICE);

        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        setupBluetoothSwitch();
        setupWifiSwitch();
    }

    private void setupBluetoothSwitch() {

        if (bluetoothAdapter == null) {
            switchBluetooth.setEnabled(false);

            Toast.makeText(
                    this,
                    "Bluetooth not supported",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.BLUETOOTH_CONNECT
            ) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.BLUETOOTH_CONNECT},
                        PERMISSION_CODE
                );

                switchBluetooth.setEnabled(false);
                return;
            }
        }

        switchBluetooth.setChecked(bluetoothAdapter.isEnabled());

        switchBluetooth.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

                if (ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.BLUETOOTH_CONNECT
                ) != PackageManager.PERMISSION_GRANTED) {

                    Toast.makeText(
                            this,
                            "Bluetooth permission required",
                            Toast.LENGTH_SHORT
                    ).show();

                    switchBluetooth.setChecked(!isChecked);
                    return;
                }
            }

            if (isChecked) {
                bluetoothAdapter.enable();

                Toast.makeText(
                        this,
                        "Bluetooth turned ON",
                        Toast.LENGTH_SHORT
                ).show();

            } else {
                bluetoothAdapter.disable();

                Toast.makeText(
                        this,
                        "Bluetooth turned OFF",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void setupWifiSwitch() {

        if (wifiManager == null) {
            switchWifi.setEnabled(false);

            Toast.makeText(
                    this,
                    "Wi-Fi not supported",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        switchWifi.setChecked(wifiManager.isWifiEnabled());

        switchWifi.setOnCheckedChangeListener((buttonView, isChecked) -> {

            wifiManager.setWifiEnabled(isChecked);

            Toast.makeText(
                    this,
                    "Wi-Fi " + (isChecked ? "turned ON" : "turned OFF"),
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {
        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == PERMISSION_CODE) {

            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                Toast.makeText(
                        this,
                        "Bluetooth permission granted",
                        Toast.LENGTH_SHORT
                ).show();

                switchBluetooth.setEnabled(true);
                switchBluetooth.setChecked(bluetoothAdapter.isEnabled());

            } else {

                Toast.makeText(
                        this,
                        "Bluetooth permission denied",
                        Toast.LENGTH_SHORT
                ).show();

                switchBluetooth.setEnabled(false);
                switchBluetooth.setChecked(false);
            }
        }
    }
}
