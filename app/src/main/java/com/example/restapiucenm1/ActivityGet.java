package com.example.restapiucenm1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.restapiucenm1.config.Personas;
import com.example.restapiucenm1.config.RestApiMethods;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ActivityGet extends AppCompatActivity {

    ListView lista;
    List<Personas> personlist;
    List<String> arrayPersonas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get);

        lista = findViewById(R.id.listaPersonas);

        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(getApplicationContext(), ActivityUpdate.class);
                intent.putExtra("id", personlist.get(position).getId());
                intent.putExtra("nombres", personlist.get(position).getNombres());
                intent.putExtra("apellidos", personlist.get(position).getApellidos());
                intent.putExtra("direccion", personlist.get(position).getDireccion());
                intent.putExtra("telefono", personlist.get(position).getTelefono());
                intent.putExtra("fechanac", personlist.get(position).getFechanac());
                intent.putExtra("foto", personlist.get(position).getFoto());
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cargar la lista cada vez que la actividad se vuelve visible
        ObtenerListaPersonas();
    }

    private void ObtenerListaPersonas() {
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, RestApiMethods.EndpointGetPersons,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            personlist = new ArrayList<>();
                            arrayPersonas = new ArrayList<>();

                            JSONArray jsonArray = new JSONArray(response);

                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject obj = jsonArray.getJSONObject(i);

                                Personas p = new Personas();
                                p.setId(obj.optString("id", ""));
                                p.setNombres(obj.optString("nombres", ""));
                                p.setApellidos(obj.optString("apellidos", ""));
                                p.setDireccion(obj.optString("direccion", ""));
                                p.setTelefono(obj.optString("telefono", ""));
                                p.setFechanac(obj.optString("fechanac", ""));
                                p.setFoto(obj.optString("foto", ""));

                                personlist.add(p);

                                arrayPersonas.add(p.getNombres() + " " + p.getApellidos());
                            }

                            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                                    getApplicationContext(),
                                    R.layout.list_item,  // Aquí se usa tu layout personalizado
                                    arrayPersonas
                            );

                            lista.setAdapter(arrayAdapter);

                        } catch (Exception ex) {
                            Toast.makeText(getApplicationContext(), "Error al parsear el JSON: " + ex.toString(), Toast.LENGTH_LONG).show();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Error en la red: " + error.toString(), Toast.LENGTH_LONG).show();
            }
        });
        queue.add(stringRequest);
    }
}