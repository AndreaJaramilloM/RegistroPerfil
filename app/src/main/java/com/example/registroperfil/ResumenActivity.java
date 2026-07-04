package com.example.registroperfil;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ResumenActivity extends AppCompatActivity {

    TextView txtNombre, txtEdad, txtCorreo, txtTelefono;
    Button btnRegresar;
    ImageView imgResumen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen);

        txtNombre = findViewById(R.id.txtNombre);
        txtEdad = findViewById(R.id.txtEdad);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtTelefono = findViewById(R.id.txtTelefono);
        imgResumen = findViewById(R.id.imgResumen);
        btnRegresar = findViewById(R.id.btnRegresar);

        Bundle datos = getIntent().getExtras();

        if (datos != null) {

            txtNombre.setText("Nombre: " + datos.getString("nombre"));
            txtEdad.setText("Edad: " + datos.getString("edad"));
            txtCorreo.setText("Correo: " + datos.getString("correo"));
            txtTelefono.setText("Teléfono: " + datos.getString("telefono"));

            byte[] fotoBytes = datos.getByteArray("foto");

            if (fotoBytes != null) {

                Bitmap bitmap = BitmapFactory.decodeByteArray(fotoBytes, 0, fotoBytes.length);
                imgResumen.setImageBitmap(bitmap);

            }
        }

        btnRegresar.setOnClickListener(v -> finish());
    }
}