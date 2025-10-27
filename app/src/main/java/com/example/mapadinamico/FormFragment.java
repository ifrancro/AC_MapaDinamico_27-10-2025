package com.example.mapadinamico;

import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import com.example.mapadinamico.R;
import com.example.mapadinamico.Lugar;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class FormFragment extends Fragment {

    private EditText etNombre, etDireccion;
    private TextView tvCoordenadas;
    private Button btnBuscar, btnGuardar;

    private Double latitud = null, longitud = null;
    private OnFormInteractionListener listener;

    public interface OnFormInteractionListener {
        void onBuscarDireccion(String nombre, String direccion, double lat, double lon);
        void onGuardarLugar(Lugar lugar);
    }

    @Override
    public void onAttach(@NonNull android.content.Context context) {
        super.onAttach(context);
        if (context instanceof OnFormInteractionListener) {
            listener = (OnFormInteractionListener) context;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_form, container, false);

        etNombre = view.findViewById(R.id.etNombre);
        etDireccion = view.findViewById(R.id.etDireccion);
        tvCoordenadas = view.findViewById(R.id.tvCoordenadas);
        btnBuscar = view.findViewById(R.id.btnBuscar);
        btnGuardar = view.findViewById(R.id.btnGuardar);

        btnBuscar.setOnClickListener(v -> buscarDireccion());
        btnGuardar.setOnClickListener(v -> guardarLugar());

        return view;
    }

    private void buscarDireccion() {
        String direccion = etDireccion.getText().toString();
        if (direccion.isEmpty()) {
            Toast.makeText(getContext(), "Ingrese una dirección", Toast.LENGTH_SHORT).show();
            return;
        }

        Geocoder geocoder = new Geocoder(getContext(), Locale.getDefault());
        try {
            List<Address> results = geocoder.getFromLocationName(direccion, 1);
            if (results != null && !results.isEmpty()) {
                Address loc = results.get(0);
                latitud = loc.getLatitude();
                longitud = loc.getLongitude();
                tvCoordenadas.setText("Lat: " + latitud + ", Lon: " + longitud);

                if (listener != null) {
                    listener.onBuscarDireccion(etNombre.getText().toString(), direccion, latitud, longitud);
                }
            } else {
                Toast.makeText(getContext(), "Dirección no encontrada", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarLugar() {
        if (latitud == null || longitud == null) {
            Toast.makeText(getContext(), "Seleccione una ubicación primero", Toast.LENGTH_SHORT).show();
            return;
        }

        Lugar lugar = new Lugar(
                etNombre.getText().toString(),
                etDireccion.getText().toString(),
                latitud,
                longitud
        );

        if (listener != null) {
            listener.onGuardarLugar(lugar);
        }

        Toast.makeText(getContext(), "Lugar guardado", Toast.LENGTH_SHORT).show();
    }

    public void actualizarCoordenadas(double lat, double lon) {
        latitud = lat;
        longitud = lon;
        tvCoordenadas.setText("Lat: " + lat + ", Lon: " + lon);
    }
}

