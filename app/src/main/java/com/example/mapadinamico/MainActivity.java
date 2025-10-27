package com.example.mapadinamico;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.example.mapadinamico.Lugar;
import com.example.mapadinamico.FormFragment;
import com.example.mapadinamico.MapFragment;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements
        MapFragment.OnLocationSelectedListener,
        FormFragment.OnFormInteractionListener {

    private FormFragment formFragment;
    private MapFragment mapFragment;
    private List<Lugar> lugaresGuardados = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        formFragment = new FormFragment();
        mapFragment = new MapFragment();

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer1, formFragment)
                .replace(R.id.fragmentContainer2, mapFragment)
                .commit();
    }

    // Cuando tocas el mapa
    @Override
    public void onLocationSelected(double lat, double lon) {
        formFragment.actualizarCoordenadas(lat, lon);
    }

    // Cuando se busca una dirección
    @Override
    public void onBuscarDireccion(String nombre, String direccion, double lat, double lon) {
        mapFragment.agregarMarcador(nombre, direccion, lat, lon);
    }

    // Cuando se guarda un lugar
    @Override
    public void onGuardarLugar(Lugar lugar) {
        lugaresGuardados.add(lugar);
        mapFragment.mostrarLugares(lugaresGuardados);
    }
}

