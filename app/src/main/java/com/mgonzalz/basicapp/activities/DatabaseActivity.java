package com.mgonzalz.basicapp.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mgonzalz.basicapp.R;
import com.mgonzalz.basicapp.db.TareasSqliteManager;
import com.mgonzalz.basicapp.model.Tarea;

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.List;

public class DatabaseActivity extends AppCompatActivity {

    private TareasSqliteManager db;
    private ArrayAdapter<Tarea> adapter; // Adaptador para lista de listas, nos sive para adaptara los ovjetos de una estructura de datos, en este caso de una lista, a una vista gráfica


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_database);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = TareasSqliteManager.getBdManager(this);

        ListView lvTareas = findViewById(R.id.lvTareas);
        lvTareas.setEmptyView(findViewById(R.id.tvVacio));

        // adaptador que usa el layout de sistema simple_list_item_2 (dos líneas de texto)
        // text1 -> titulo , text2 -> descripcion
        // método callback para actualizar la lista
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_2, android.R.id.text1, new ArrayList<>()){
            // Clase anónima que hereda de ArrayAdapter para poder sobreescribir un método.
            // GetView v a a ser invocado por listvirw para mostrar cad aitem de la list,a pasa la posición y leugo
            @NonNull
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Tarea tarea = getItem(position);

                TextView text1 = view.findViewById(android.R.id.text1);
                TextView text2 = view.findViewById(android.R.id.text2);
                text1.setText(tarea.getTitulo());
                text2.setText(tarea.getDescripcion());
                return view;
            }
        };
        lvTareas.setAdapter(adapter);
        insertarDatosDePrueba();
    }

    private void cargarTareas() {
        List<Tarea> tareas = db.getAllTareas();
        adapter.clear();
        adapter.addAll(tareas);
        adapter.notifyDataSetChanged(); // repintar y notificaiar al lsitview y mostrarse
    } // Se puede invocar en el onvreate epro cada vez q arranque la activada se activaria oncreate y si teenemos cargar treas, las cargaria en el adpaatafo y s emostrarian pero si nos vmaos a otra actividad, al completar y volver a atrás no se invoca oncreate entonces la tenemos actualizada bdd pero no lista pero resume si pro eso se usa ese:

    @Override
    protected void onResume() {
        super.onResume();
        cargarTareas(); // aqui la actividad pide los datos, pero leugo se hará reactivo y eso es que la bbdd avisa a la vista ---> en otro omento
    }

    // Podemos crear actividades en la actividad o en la BBDD (en tareassqlitemanager en el onCreate)
    private void insertarDatosDePrueba() {
        if (db.getAllTareas().isEmpty()) {
            db.addTarea(new Tarea(0, "Tarea 1", "Descripción de la tarea 1"));
            db.addTarea(new Tarea(0, "Tarea 2", "Descripción de la tarea 2"));
            db.addTarea(new Tarea(0, "Tarea 3", "Descripción de la tarea 3"));
        }
    }
}