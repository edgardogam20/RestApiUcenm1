package com.example.restapiucenm1;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.restapiucenm1.config.RestApiMethods;

import org.json.JSONObject;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class ActivityUpdate extends AppCompatActivity {

    EditText id, nombres, apellidos, direccion, telefono, fechanac;
    Button btnUpdate;
    String foto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        id = findViewById(R.id.id_update);
        nombres = findViewById(R.id.nombres_update);
        apellidos = findViewById(R.id.apellidos_update);
        direccion = findViewById(R.id.direccion_update);
        telefono = findViewById(R.id.telefono_update);
        fechanac = findViewById(R.id.fecha_update);
        btnUpdate = findViewById(R.id.btnUpdate);

        id.setVisibility(View.GONE);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            id.setText(extras.getString("id"));
            nombres.setText(extras.getString("nombres"));
            apellidos.setText(extras.getString("apellidos"));
            direccion.setText(extras.getString("direccion"));
            telefono.setText(extras.getString("telefono"));
            fechanac.setText(extras.getString("fechanac"));
            foto = extras.getString("foto");
        }

        fechanac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int day = c.get(Calendar.DAY_OF_MONTH);
                int month = c.get(Calendar.MONTH);
                int year = c.get(Calendar.YEAR);

                DatePickerDialog datePickerDialog = new DatePickerDialog(ActivityUpdate.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        fechanac.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year);
                    }
                }, year, month, day);
                datePickerDialog.show();
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdatePerson();
            }
        });
    }

    private void UpdatePerson() {
        RequestQueue queue = Volley.newRequestQueue(this);
        Map<String, String> parametros = new HashMap<>();
        parametros.put("id", id.getText().toString());
        parametros.put("nombres", nombres.getText().toString());
        parametros.put("apellidos", apellidos.getText().toString());
        parametros.put("direccion", direccion.getText().toString());
        parametros.put("telefono", telefono.getText().toString());
        parametros.put("fechanac", fechanac.getText().toString());
        parametros.put("foto", foto);

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, RestApiMethods.EndpointUpdatePerson, new JSONObject(parametros),
                response -> {
                    Toast.makeText(getApplicationContext(), "Persona actualizada con éxito.", Toast.LENGTH_LONG).show();
                    finish();
                }, error -> Toast.makeText(getApplicationContext(), "Error al actualizar: " + error.toString(), Toast.LENGTH_LONG).show());

        queue.add(jsonObjectRequest);
    }
}