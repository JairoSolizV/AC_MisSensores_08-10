package com.example.ac_missensores_08_10;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvSensores;
    private Button btnActualizar;
    private SensorManager gestorSensores;
    private SensorAdapter adapter;
    private final List<Sensor> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvSensores = findViewById(R.id.rvSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        rvSensores.setLayoutManager(new GridLayoutManager(this, 2));
        rvSensores.setHasFixedSize(true);
        adapter = new SensorAdapter(data);
        rvSensores.setAdapter(adapter);

        cargarSensores();

        btnActualizar.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(MainActivity.this, "Lista actualizada", Toast.LENGTH_LONG).show();
        });
    }

    private void cargarSensores() {
        data.clear();
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        data.addAll(lista);
        adapter.notifyDataSetChanged();
    }
}
