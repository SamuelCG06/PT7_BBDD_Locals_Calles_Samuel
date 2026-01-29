package com.example.pt7_bbdd_locals_calles_samuel;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.ViewHolder> {

    private List<Vehicle> vehicles;
    private Context context;

    public VehicleAdapter(List<Vehicle> vehicles, Context context) {
        this.vehicles = vehicles;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.vehicles, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Vehicle v = vehicles.get(position);
        holder.txtMatricula.setText("Matrícula: " + v.getMatricula());
        holder.txtInfo.setText(v.getMarca() + " " + v.getModel());
        holder.txtPropietario.setText("Prop: " + v.getNom() + " " + v.getCognoms());
    }

    @Override
    public int getItemCount() {
        return vehicles.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtMatricula, txtInfo, txtPropietario;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtMatricula = itemView.findViewById(R.id.txtMatricula);
            txtInfo = itemView.findViewById(R.id.txtInfo);
            txtPropietario = itemView.findViewById(R.id.txtPropietario);

            itemView.setOnClickListener(v -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Donar de Baixa");
                builder.setMessage("Vols eliminar el vehicle amb matrícula " + vehicles.get(getAdapterPosition()).getMatricula() + "?");
                builder.setPositiveButton("Sí", (dialog, which) -> {
                    gestorDades db = new gestorDades(context);
                    db.deleteVehicle(vehicles.get(getAdapterPosition()));

                    vehicles.remove(getAdapterPosition());
                    notifyItemRemoved(getAdapterPosition());
                    notifyItemRangeChanged(getAdapterPosition(), vehicles.size());
                    Toast.makeText(context, "Vehicle donat de baixa", Toast.LENGTH_SHORT).show();
                });
                builder.setNegativeButton("No", null);
                builder.show();
            });
        }
    }
}