package com.mgonzalz.basicapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mgonzalz.basicapp.activities.AcercaDeActivity;
import com.mgonzalz.basicapp.activities.DatabaseActivity;

public class MainActivity extends AppCompatActivity {
    // Esta actividad es la que inicialmente se muestra. Viene por defecto.

    private TextView tvResultado; // Clase en memoria para manipular el componente gráfico que asociamos abajo con findViewById.
    private Button btAcercaDe, btOperar;
    private EditText editNumber1, editNumber2;

    private RadioButton rbSumar;
    private int resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); // Aqui relacionamos la actividad con la vista
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        this.asignaComponentes(); // Reorganización más clean
    }

    private void asignaComponentes(){
        btAcercaDe = findViewById(R.id.btAcercaDe);
        // btCambiarTexto.setOnClickListener(this::onBtCambiarTexto); // Asociar un oyente a un evento. De manera dinámica. Opción 1.
        btAcercaDe.setOnClickListener(v-> {
            // Lanzar una actividad nueva. Para lanzar actividad nueva hay que instanciar un Intent.
            Intent i = new Intent(this, AcercaDeActivity.class); // Intent EXPLÍCITO
            i.putExtra("resOperation", resultado);
            startActivity(i);
        });
        tvResultado = findViewById(R.id.tvResultado);
        editNumber1 = findViewById(R.id.editNumber1);
        editNumber2 = findViewById(R.id.editNumber2);
        btOperar = findViewById(R.id.btOperar);
        btOperar.setOnClickListener(v -> onBtOperar(v)); // Asociar un oyente a un evento. De manera dinámica. Para la suma.
        rbSumar = findViewById(R.id.rbSumar);

    }

    // Declaración de oyente, todos se declaran como un método que no devuelve nada y que recibe una View.
    public void onBtCambiarTexto(View v){
        // tvMensaje.setText("Pulsaste el botón");
        // Toast no está asociado a ninguna actividad.
        // ApplicationContext sirve para acceder a los recursos de la aplicación. A diferencia de ActivityContext que solo sirve para la actividad.
        Toast.makeText(getApplicationContext(), "Pulsaste el botón", Toast.LENGTH_SHORT).show();
    }
    // Asociación de un oyente a un evento de forma ESTÁTICA: Esto ocurre a través del layout en interfaz gráfica en Attributes > On Click.
    // Ahi salen todas las funciones asociadas a la vista que devuelvan VOID.

    // Asociación dinámica, se asigna el oyente de forma programática, no está en el layout.

    // Forma estática:
    public void onBtOperar(View v) {
        int numberOne = Integer.parseInt(editNumber1.getText().toString()); // Devuelve el número entero a partir del texto que contiene el edittext.
        int numberTwo = Integer.parseInt(editNumber2.getText().toString());
        resultado = 0;
        if (rbSumar.isChecked()) {
            resultado = numberOne + numberTwo;
        } else {
            resultado = numberOne - numberTwo;
        }
        tvResultado.setText(getText(R.string.mensajeResultado) + " " + resultado);
    }

    public void onBtTareas(View v){
        Intent i = new Intent(this, DatabaseActivity.class); // Intent EXPLÍCITO
        startActivity(i);
    }
}