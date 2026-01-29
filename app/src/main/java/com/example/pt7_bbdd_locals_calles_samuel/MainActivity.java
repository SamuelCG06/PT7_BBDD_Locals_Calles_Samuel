package com.example.pt7_bbdd_locals_calles_samuel;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    EditText etNom, etCognoms, etTelefon, etMarca, etModel, etMatricula;
    Button btnAlta, btnConsultar;
    RecyclerView recyclerView;
    gestorDades db;
    List<Vehicle> listaVehiculos;
    VehicleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNom = findViewById(R.id.etNom);
        etCognoms = findViewById(R.id.etCognoms);
        etTelefon = findViewById(R.id.etTelefon);
        etMarca = findViewById(R.id.etMarca);
        etModel = findViewById(R.id.etModel);
        etMatricula = findViewById(R.id.etMatricula);
        btnAlta = findViewById(R.id.btnAlta);
        btnConsultar = findViewById(R.id.btnConsultar);
        recyclerView = findViewById(R.id.recyclerView);

        db = new gestorDades(this);
        listaVehiculos = db.getAllVehicles();

        adapter = new VehicleAdapter(listaVehiculos, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAlta.setOnClickListener(v -> {
        String nom = etNom.getText().toString();
        String cognoms = etCognoms.getText().toString();
        String telf = etTelefon.getText().toString();
        String marca = etMarca.getText().toString();
        String model = etModel.getText().toString();
        String mat = etMatricula.getText().toString().toUpperCase();

        if (mat.isEmpty() || nom.isEmpty()) {
            Toast.makeText(this, "Falten dades obligatòries (Nom i Matrícula)", Toast.LENGTH_SHORT).show();
            return;
        }

            Vehicle nuevo = new Vehicle(0, nom, cognoms, telf, marca, model, mat);


            boolean exito = db.addVehicle(nuevo);

            if (exito) {
                listaVehiculos.add(nuevo);
                adapter.notifyItemInserted(listaVehiculos.size() - 1);
                limpiarCampos();
                Toast.makeText(this, "Vehicle donat d'alta correctament", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "ERROR: Ja existeix un vehicle amb aquesta matrícula", Toast.LENGTH_LONG).show();
            }
        });

        btnConsultar.setOnClickListener(v -> {
            String mat = etMatricula.getText().toString().toUpperCase();
            if (mat.isEmpty()) {
                Toast.makeText(this, "Escriu una matrícula per consultar", Toast.LENGTH_SHORT).show();
                return;
            }

            Vehicle encontrado = db.getOwnerByMatricula(mat);
                if (encontrado != null) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this);
                    builder.setTitle("Propietari Trobat");
                    builder.setMessage("Nom: " + encontrado.getNom() + "\n" +
                    "Cognoms: " + encontrado.getCognoms() + "\n" +
                    "Telèfon: " + encontrado.getTelefon());
                    builder.setPositiveButton("OK", null);
                    builder.show();
                } else {
                    Toast.makeText(this, "No s'ha trobat cap vehicle amb matrícula: " + mat, Toast.LENGTH_SHORT).show();
                }
            });
        }

        private void limpiarCampos() {
            etNom.setText("");
            etCognoms.setText("");
            etTelefon.setText("");
            etMarca.setText("");
            etModel.setText("");
            etMatricula.setText("");
    }
}