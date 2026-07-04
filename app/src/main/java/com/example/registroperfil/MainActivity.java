package com.example.registroperfil;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.content.Intent;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import android.widget.Toast;
import android.content.Intent;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etEdad, etCorreo, etTelefono;
    Button btnFoto, btnGuardar;
    ImageView imgFoto;

    Bitmap fotoBitmap;
    private static final int REQUEST_IMAGE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etEdad = findViewById(R.id.etEdad);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);

        imgFoto = findViewById(R.id.imgFoto);

        btnFoto = findViewById(R.id.btnFoto);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnFoto.setOnClickListener(v -> {

            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, REQUEST_IMAGE);

        });

        btnGuardar.setOnClickListener(v -> {

            String nombre = etNombre.getText().toString().trim();
            String edad = etEdad.getText().toString().trim();
            String correo = etCorreo.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();

            if (nombre.isEmpty() || edad.isEmpty() || correo.isEmpty() || telefono.isEmpty()) {

                Toast.makeText(MainActivity.this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            if (fotoBitmap == null) {
                Toast.makeText(MainActivity.this,
                        "Debe tomar una fotografía",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, ResumenActivity.class);

            intent.putExtra("nombre", nombre);
            intent.putExtra("edad", edad);
            intent.putExtra("correo", correo);
            intent.putExtra("telefono", telefono);

// Enviar la foto
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            fotoBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            byte[] fotoBytes = stream.toByteArray();
            intent.putExtra("foto", fotoBytes);

            startActivity(intent);

        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE && resultCode == RESULT_OK) {

            fotoBitmap = (Bitmap) data.getExtras().get("data");

            imgFoto.setImageBitmap(fotoBitmap);

        }
    }


}
