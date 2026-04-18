package com.example.projettws;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.*;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.projettws.beans.student;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Activité permettant d'ajouter un étudiant via le web service PHP.
 */
public class ajt_student extends AppCompatActivity implements View.OnClickListener {

    private EditText inputNom, inputPrenom;
    private Spinner  spinnerVille;
    private RadioButton radioHomme, radioFemme;
    private Button  btnAjouter;
    private RequestQueue queue;

    // URL du web service (10.0.2.2 = localhost depuis l'émulateur)
    private static final String WS_URL = "http://10.0.2.2/LAB9/ws/ajouter_student.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ajouter_student);

        // Liaison des vues
        inputNom     = findViewById(R.id.inputNom);
        inputPrenom  = findViewById(R.id.inputPrenom);
        spinnerVille = findViewById(R.id.spinnerVille);
        radioHomme   = findViewById(R.id.radioHomme);
        radioFemme   = findViewById(R.id.radioFemme);
        btnAjouter   = findViewById(R.id.btnAjouter);

        // Initialise la file de requêtes Volley
        queue = Volley.newRequestQueue(this);
        btnAjouter.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnAjouter) {
            envoyerRequete();
        }
    }

    /**
     * Envoie les données du formulaire au web service via une requête POST.
     */
    private void envoyerRequete() {
        String nom = inputNom.getText().toString().trim();
        String prenom = inputPrenom.getText().toString().trim();
        boolean hasError = false;

        // Réinitialiser les erreurs
        inputNom.setError(null);
        inputPrenom.setError(null);

        // Validation des deux champs simultanément
        if (nom.isEmpty()) {
            inputNom.setError("Le nom est requis");
            hasError = true;
        }

        if (prenom.isEmpty()) {
            inputPrenom.setError("Le prénom est requis");
            hasError = true;
        }

        if (hasError) {
            return;
        }

        StringRequest req = new StringRequest(Request.Method.POST, WS_URL,
                response -> {
                    Log.d("WS_RESPONSE", response);
                    // Parse la réponse JSON avec Gson
                    Type listType = new TypeToken<Collection<student>>(){}.getType();
                    Collection<student> liste = new Gson().fromJson(response, listType);
                    if (liste != null) {
                        for (student s : liste) {
                            Log.d("STUDENT", s.toString());
                        }
                    }
                    Toast.makeText(this, "Étudiant ajouté ✓", Toast.LENGTH_SHORT).show();
                    
                    // Vider les champs après succès
                    inputNom.setText("");
                    inputPrenom.setText("");
                    inputNom.requestFocus();
                },
                error -> {
                    Log.e("WS_ERROR", "Erreur réseau : " + error.getMessage());
                    Toast.makeText(this, "Erreur de connexion", Toast.LENGTH_SHORT).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                // Paramètres POST envoyés au serveur PHP
                String genre = radioHomme.isChecked() ? "homme" : "femme";
                Map<String, String> params = new HashMap<>();
                params.put("lastname",  nom);
                params.put("firstname", prenom);
                params.put("city",      spinnerVille.getSelectedItem().toString());
                params.put("gender",    genre);
                return params;
            }
        };
        queue.add(req);
    }
}