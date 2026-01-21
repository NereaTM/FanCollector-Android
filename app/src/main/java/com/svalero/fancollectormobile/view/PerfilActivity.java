package com.svalero.fancollectormobile.view;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.preference.PreferenceManager;

import com.svalero.fancollectormobile.R;
import com.svalero.fancollectormobile.util.MenuUtils;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;

public class PerfilActivity extends AppCompatActivity implements LocationListener {

    private static final int REQUEST_LOCATION = 100;
    private static final int REQUEST_GALERIA = 200;

    private static final String PREFS = "perfil_prefs";
    private static final String KEY_LAT = "lat";
    private static final String KEY_LON = "lon";
    private static final String KEY_FOTO = "foto";

    private MapView map;
    private LocationManager locationManager;
    private Location ultimaUbicacion;

    private ImageView imgPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue(getPackageName());
        setContentView(R.layout.activity_perfil);

        imgPerfil = findViewById(R.id.imgPerfil);
        cargarFotoPerfilSeguro();

        Button btnCambiarFoto = findViewById(R.id.btnCambiarFoto);
        btnCambiarFoto.setOnClickListener(v -> abrirGaleria());

        TextView tvPerfil = findViewById(R.id.tvPerfil);
        tvPerfil.setText(
                "Usuario: Nerea\n" +
                        "ID: 1\n" +
                        "Email: admin@gmail.com"
        );

        map = findViewById(R.id.map);
        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        cargarUbicacionGuardada();

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
        comprobarPermisos();

        Button btnGuardar = findViewById(R.id.btnGuardarUbicacion);
        btnGuardar.setOnClickListener(v -> mostrarDialogoGuardarUbicacion());
    }

    private double obtenerZoomPreferido() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        String valor = prefs.getString("pref_mapa_zoom", "14");
        try {
            return Double.parseDouble(valor);
        } catch (Exception e) {
            return 14.0;
        }
    }

    private void abrirGaleria() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        startActivityForResult(intent, REQUEST_GALERIA);
    }

    private void cargarFotoPerfilSeguro() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String uriString = prefs.getString(KEY_FOTO, null);

        if (uriString == null) {
            return;
        }

        try {
            Uri uri = Uri.parse(uriString);
            getContentResolver().openInputStream(uri).close();
            imgPerfil.setImageURI(uri);
        } catch (Exception e) {
            prefs.edit().remove(KEY_FOTO).apply();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_GALERIA && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri != null) {

                try {
                    getContentResolver().takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                    );

                    imgPerfil.setImageURI(uri);

                    SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
                    prefs.edit().putString(KEY_FOTO, uri.toString()).apply();
                } catch (Exception e) {
                    Toast.makeText(this, "Error al cargar la imagen", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    private void cargarUbicacionGuardada() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        double zoom = obtenerZoomPreferido();

        if (prefs.contains(KEY_LAT) && prefs.contains(KEY_LON)) {
            double lat = Double.longBitsToDouble(prefs.getLong(KEY_LAT, 0));
            double lon = Double.longBitsToDouble(prefs.getLong(KEY_LON, 0));
            GeoPoint punto = new GeoPoint(lat, lon);
            map.getController().setZoom(zoom);
            map.getController().setCenter(punto);
        } else {
            GeoPoint zaragoza = new GeoPoint(41.6488, -0.8891);
            map.getController().setZoom(zoom);
            map.getController().setCenter(zaragoza);
        }
    }

    private void mostrarDialogoGuardarUbicacion() {
        new AlertDialog.Builder(this)
                .setTitle(getString(R.string.guardar_ubicacion))
                .setMessage(getString(R.string.confirmar_guardar_ubicacion))
                .setPositiveButton(getString(R.string.si), (dialog, which) -> guardarUbicacion())
                .setNegativeButton(getString(R.string.no), null)
                .show();
    }

    private void guardarUbicacion() {
        if (ultimaUbicacion == null) {
            return;
        }

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        prefs.edit()
                .putLong(KEY_LAT, Double.doubleToRawLongBits(ultimaUbicacion.getLatitude()))
                .putLong(KEY_LON, Double.doubleToRawLongBits(ultimaUbicacion.getLongitude()))
                .apply();

        Toast.makeText(
                this,
                getString(R.string.ubicacion_guardada),
                Toast.LENGTH_SHORT
        ).show();
    }

    private void comprobarPermisos() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION
            );
        } else {
            iniciarGPS();
        }
    }

    private void iniciarGPS() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    2000,
                    5,
                    this
            );
        }
    }

    @Override
    public void onLocationChanged(Location location) {
        ultimaUbicacion = location;
        GeoPoint punto = new GeoPoint(location.getLatitude(), location.getLongitude());
        map.getController().setZoom(obtenerZoomPreferido());
        map.getController().setCenter(punto);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_LOCATION &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            iniciarGPS();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        return MenuUtils.onCreateOptionsMenu(this, menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (MenuUtils.onOptionsItemSelected(this, item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
