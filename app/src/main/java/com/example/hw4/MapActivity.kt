package com.example.hw4

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.PolylineOptions

class MapActivity : AppCompatActivity(), OnMapReadyCallback {
    private var map: GoogleMap? = null

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
            if (result.values.any { it }) {
                enableMyLocation()
            } else {
                // 拒絕權限仍可看地圖，只是不顯示目前位置
                Toast.makeText(this, "未允許定位，地圖不會顯示目前位置", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = FrameLayout(this).apply { id = View.generateViewId() }
        setContentView(container)
        ViewCompat.setOnApplyWindowInsetsListener(container) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val fragment = supportFragmentManager.findFragmentByTag(MAP_TAG) as? SupportMapFragment
            ?: SupportMapFragment.newInstance().also {
                supportFragmentManager.beginTransaction().add(container.id, it, MAP_TAG).commitNow()
            }
        fragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap
        PLACES.forEach { (name, position) ->
            googleMap.addMarker(MarkerOptions().position(position).title(name).draggable(true))
        }
        googleMap.addPolyline(PolylineOptions().addAll(ROUTE).color(Color.BLUE).width(10f))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(25.035, 121.54), 13f))
        googleMap.uiSettings.isZoomControlsEnabled = true

        if (hasLocationPermission()) {
            enableMyLocation()
        } else {
            permissionLauncher.launch(
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
            )
        }
    }

    private fun hasLocationPermission() = listOf(
        Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION
    ).any { ContextCompat.checkSelfPermission(this, it) == PackageManager.PERMISSION_GRANTED }

    @SuppressLint("MissingPermission")
    private fun enableMyLocation() {
        if (hasLocationPermission()) map?.isMyLocationEnabled = true
    }

    companion object {
        private const val MAP_TAG = "map"

        private val TAIPEI_101 = LatLng(25.033611, 121.565000)
        private val TAIPEI_STATION = LatLng(25.047924, 121.517081)

        private val PLACES = listOf("台北101" to TAIPEI_101, "台北車站" to TAIPEI_STATION)
        private val ROUTE = listOf(TAIPEI_101, LatLng(25.032435, 121.534905), TAIPEI_STATION)
    }
}
