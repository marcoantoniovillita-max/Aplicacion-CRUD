package com.example.crudlibro;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// ¡Aquí importamos tus clases desde las nuevas carpetas!
import com.example.crudlibro.controladores.LibroBD;
import com.example.crudlibro.modelos.Libro;

public class GestionarLibroActivity extends AppCompatActivity implements View.OnClickListener {

    Context context;
    EditText txttitulo, txtsubtitulo, txtisbn, txtautor, txtaniopublicacion, txtprecio;
    Button btnguardar, btnborrar, btnlimpiar;
    int id;
    LibroBD libroBD;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestionar_libro); // Nombre corregido
        init();
    }

    private void init(){
        context = getApplicationContext();
        txttitulo = findViewById(R.id.ges_txttitulo);
        txtsubtitulo = findViewById(R.id.ges_txtsubtitulo);
        txtautor = findViewById(R.id.ges_txtautor);
        txtisbn = findViewById(R.id.ges_txtisbn);
        txtaniopublicacion = findViewById(R.id.ges_txtaniopublicacion);
        txtprecio = findViewById(R.id.ges_txtprecio);

        btnguardar = findViewById(R.id.ges_btnguardar);
        btnborrar = findViewById(R.id.ges_btnborrar);
        btnlimpiar = findViewById(R.id.ges_btnlimpiar);

        btnguardar.setOnClickListener(this);
        btnborrar.setOnClickListener(this);
        btnlimpiar.setOnClickListener(this);

        Intent i = getIntent();
        Bundle bolsa = i.getExtras();

        if (bolsa != null) {
            id = bolsa.getInt("id");
            if( id != 0 ){
                txttitulo.setText( bolsa.getString("titulo") );
                txtsubtitulo.setText( bolsa.getString("subtitulo") );
                txtautor.setText( bolsa.getString("autor") );
                txtisbn.setText( bolsa.getString("isbn") );
                txtaniopublicacion.setText( String.valueOf(bolsa.getInt("anio_publicacion")) );
                txtprecio.setText( String.valueOf(bolsa.getDouble("precio")) );
                btnguardar.setVisibility(View.VISIBLE);
                btnborrar.setVisibility(View.VISIBLE);
            } else {
                btnborrar.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void onClick(View view) {
        int idBoton = view.getId();
        if (idBoton == R.id.ges_btnguardar) {
            guardar();
        } else if (idBoton == R.id.ges_btnborrar) {
            borrar();
        } else if (idBoton == R.id.ges_btnlimpiar) {
            limpiarCampos();
        }
    }

    private void limpiarCampos(){
        id = 0;
        txttitulo.setText( "" );
        txtsubtitulo.setText( "" );
        txtautor.setText( "" );
        txtisbn.setText( "" );
        txtaniopublicacion.setText( "" );
        txtprecio.setText( "" );
    }

    private Libro llenarDatosLibro(){
        Libro libro = new Libro();
        String t = txttitulo.getText().toString();
        String s = txtsubtitulo.getText().toString();
        String a = txtautor.getText().toString();
        String i = txtisbn.getText().toString();
        String anio = txtaniopublicacion.getText().toString();
        String precio = txtprecio.getText().toString();

        libro.setId( id );
        libro.setTitulo( t );
        libro.setSubtitulo( s );
        libro.setAutor( a );
        libro.setIsbn( i );

        if(!anio.isEmpty()) libro.setAnioPublicacion( Integer.parseInt( anio ) );
        if(!precio.isEmpty()) libro.setPrecio( Double.parseDouble( precio ) );

        return libro;
    }

    private void guardar(){
        libroBD = new LibroBD(context, "LibrosBD.db", null, 1);
        Libro libro = llenarDatosLibro();
        if( id == 0 ){
            libroBD.agregar(libro);
            Toast.makeText(context, "Guardado Nuevo OK", Toast.LENGTH_LONG).show();
            limpiarCampos();
        } else {
            libroBD.actualizar(id, libro);
            Toast.makeText(context, "Actualizado Existente OK", Toast.LENGTH_LONG).show();
            finish(); // Cierra la pantalla y regresa a la lista
        }
    }

    private void borrar(){
        libroBD = new LibroBD(context, "LibrosBD.db", null, 1);
        if( id == 0 ){
            Toast.makeText(context, "No es posible borrar", Toast.LENGTH_LONG).show();
        } else {
            libroBD.borrar(id);
            Toast.makeText(context, "Se borró el registro", Toast.LENGTH_LONG).show();
            finish(); // Cierra la pantalla
        }
    }
}