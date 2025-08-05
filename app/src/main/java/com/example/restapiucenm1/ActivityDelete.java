package com.example.restapiucenm1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.restapiucenm1.config.RestApiMethods;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ActivityDelete extends AppCompatActivity {

    EditText idDelete;
    Button btnDeletePerson;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        idDelete = findViewById(R.id.id_delete);
        btnDeletePerson = findViewById(R.id.btnDeletePerson);

        btnDeletePerson.setOnClickListener(v -> {
            DeletePerson();
        });
    }

    private void DeletePerson() {
        RequestQueue queue = Volley.newRequestQueue(this);
        Map<String, String> parametros = new HashMap<>();
        parametros.put("id", idDelete.getText().toString());

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, RestApiMethods.EndpointDeletePerson, new JSONObject(parametros),
                response -> {
                    Toast.makeText(getApplicationContext(), "Persona eliminada con éxito.", Toast.LENGTH_LONG).show();
                    idDelete.setText(""); // Limpia el campo
                }, error -> {
            Toast.makeText(getApplicationContext(), "Error al eliminar: " + error.toString(), Toast.LENGTH_LONG).show();
        });

        queue.add(jsonObjectRequest);
    }
}