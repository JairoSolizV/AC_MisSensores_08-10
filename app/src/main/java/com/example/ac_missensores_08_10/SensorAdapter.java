package com.example.ac_missensores_08_10;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorVH> {

    private final List<Sensor> items;

    public SensorAdapter(List<Sensor> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public SensorVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sensor, parent, false);
        return new SensorVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorVH h, int position) {
        Sensor s = items.get(position);

        String nombre = s.getName();
        String vendor = s.getVendor();
        String tipo = s.getStringType() != null ? s.getStringType() : ("TYPE_" + s.getType());
        String version = "v" + s.getVersion();
        String power = s.getPower() + " mA";
        String resol = s.getResolution() + " res";
        String rango = s.getMaximumRange() + " max";

        h.tvNombre.setText(nombre);
        h.tvVendor.setText(vendor);
        h.tvTipo.setText(tipo);
        h.tvVersion.setText(version);
        h.tvPower.setText(power);
        h.tvResolucion.setText(resol);
        h.tvRango.setText(rango);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class SensorVH extends RecyclerView.ViewHolder {
        CardView card;
        TextView tvNombre, tvVendor, tvTipo, tvVersion, tvPower, tvResolucion, tvRango;

        public SensorVH(@NonNull View itemView) {
            super(itemView);
            card = (CardView) itemView;
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvVendor = itemView.findViewById(R.id.tvVendor);
            tvTipo = itemView.findViewById(R.id.tvTipo);
            tvVersion = itemView.findViewById(R.id.tvVersion);
            tvPower = itemView.findViewById(R.id.tvPower);
            tvResolucion = itemView.findViewById(R.id.tvResolucion);
            tvRango = itemView.findViewById(R.id.tvRango);
        }
    }
}
