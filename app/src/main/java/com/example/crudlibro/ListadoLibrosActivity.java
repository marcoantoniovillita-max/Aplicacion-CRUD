package com.example.crudlibro;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// Importes de tus carpetas
import com.example.crudlibro.controladores.LibroBD;
import com.example.crudlibro.controladores.SelectListener;
import com.example.crudlibro.modelos.Libro;

import java.util.ArrayList;

public class ListadoLibrosActivity extends AppCompatActivity implements SelectListener {

    RecyclerView recyclerView;
    LibroBD libroBD;
    ArrayList<Libro> listaLibros;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listado_libros);

        recyclerView = findViewById(R.id.recyclerview_libros);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        libroBD = new LibroBD(this, "LibrosBD.db", null, 1);
        cargarLista();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista() {
        listaLibros = libroBD.listarTodos();
        LibroAdapter adapter = new LibroAdapter(listaLibros, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onItemClicked(Libro libro) {
        Intent intent = new Intent(ListadoLibrosActivity.this, GestionarLibroActivity.class);
        intent.putExtra("id", libro.getId());
        intent.putExtra("titulo", libro.getTitulo());
        intent.putExtra("subtitulo", libro.getSubtitulo());
        intent.putExtra("autor", libro.getAutor());
        intent.putExtra("isbn", libro.getIsbn());
        intent.putExtra("anio_publicacion", libro.getAnioPublicacion());
        intent.putExtra("precio", libro.getPrecio());
        startActivity(intent);
    }

    // Adaptador interno para la lista
    public class LibroAdapter extends RecyclerView.Adapter<LibroAdapter.ViewHolder> {
        private ArrayList<Libro> libros;
        private SelectListener listener;

        public LibroAdapter(ArrayList<Libro> libros, SelectListener listener) {
            this.libros = libros;
            this.listener = listener;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            // Usa el item_list.xml que tienes en tus layouts
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Libro libro = libros.get(position);
            holder.txtTitulo.setText(libro.getTitulo());
            holder.txtSubtitulo.setText(libro.getSubtitulo());

            holder.itemView.setOnClickListener(v -> listener.onItemClicked(libro));
        }

        @Override
        public int getItemCount() { return libros.size(); }

        public class ViewHolder extends RecyclerView.ViewHolder {
            TextView txtTitulo, txtSubtitulo;
            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                txtTitulo = itemView.findViewById(R.id.item_titulo);
                txtSubtitulo = itemView.findViewById(R.id.item_subtitulo);
            }
        }
    }
}