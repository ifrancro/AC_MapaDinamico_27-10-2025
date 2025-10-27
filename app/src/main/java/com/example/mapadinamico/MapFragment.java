package com.example.mapadinamico;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.mapadinamico.R;
import com.example.mapadinamico.Lugar;

import org.osmdroid.events.MapEventsReceiver;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.MapEventsOverlay;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment {

    private MapView mapView;
    private OnLocationSelectedListener listener;
    private List<Marker> marcadores = new ArrayList<>();

    public interface OnLocationSelectedListener {
        void onLocationSelected(double lat, double lon);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnLocationSelectedListener) {
            listener = (OnLocationSelectedListener) context;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        mapView = view.findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.getController().setZoom(14.0);
        mapView.getController().setCenter(new GeoPoint(-34.6037, -58.3816)); // Buenos Aires

        // Permitir clics en el mapa
        MapEventsOverlay overlay = new MapEventsOverlay(new MapEventsReceiver() {
            @Override
            public boolean singleTapConfirmedHelper(GeoPoint p) {
                agregarMarcador("Ubicación seleccionada", "", p.getLatitude(), p.getLongitude());
                if (listener != null) {
                    listener.onLocationSelected(p.getLatitude(), p.getLongitude());
                }
                return true;
            }

            @Override
            public boolean longPressHelper(GeoPoint p) {
                return false;
            }
        });

        mapView.getOverlays().add(overlay);

        return view;
    }

    // 🔹 Agrega un marcador en el mapa
    public void agregarMarcador(String nombre, String direccion, double lat, double lon) {
        GeoPoint punto = new GeoPoint(lat, lon);
        Marker marker = new Marker(mapView);
        marker.setPosition(punto);
        marker.setTitle(nombre.isEmpty() ? "Lugar guardado" : nombre);
        marker.setSubDescription(direccion);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        mapView.getOverlays().add(marker);
        mapView.invalidate();
        marcadores.add(marker);
        mapView.getController().setCenter(punto); // Centra el mapa
    }

    // 🔹 Muestra todos los lugares guardados
    public void mostrarLugares(List<Lugar> lugares) {
        for (Lugar l : lugares) {
            agregarMarcador(l.getNombre(), l.getDireccion(), l.getLat(), l.getLon());
        }
    }
}
