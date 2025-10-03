package mx.tesoem.isc.tsdmh_7s21_252_hcap1p3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class principalActivity extends AppCompatActivity {
    Button btnsumar, btnresta, btnmul, btndividir, btncubo, btnelevar, btnpotencia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnsumar = findViewById(R.id.btnsumar);
        btnresta = findViewById(R.id.btnresta);
        btnmul = findViewById(R.id.btnmul);
        btndividir = findViewById(R.id.btndividir);
        btncubo = findViewById(R.id.btncubo);
        btnpotencia = findViewById(R.id.btnpotencia);
        btnelevar = findViewById(R.id.btnelevar);
    }

    public void onClicksuma(View v) {
        {
            Intent intent = new Intent(this, SumaActivity.class);
            intent.putExtra("boton", btnsumar.getText().toString());
            startActivity(intent);
        }
    }

    public void onClickresta(View v) {
        Intent intent = new Intent(this, RestaActivity.class);
        intent.putExtra("boton", btnresta.getText().toString());
        startActivity(intent);
    }

    public void onClickmul(View v) {
        Intent intent = new Intent(this, MultiplicacionActivity.class);
        intent.putExtra("boton", btnmul.getText().toString());
        startActivity(intent);
    }

    public void onClickdividir(View v) {
        Intent intent = new Intent(this, DivisionActivity.class);
        intent.putExtra("boton", btndividir.getText().toString());
        startActivity(intent);
    }

    public void onClickcubo(View v) {
        Intent intent = new Intent(this, CuboActivity.class);
        intent.putExtra("boton", btncubo.getText().toString());
        startActivity(intent);
    }

    public void onClickelevar(View v) {
        Intent intent = new Intent(this, ElevarActivity.class);
        intent.putExtra("boton", btnelevar.getText().toString());
        startActivity(intent);
    }

    public void onClickpotencia(View v) {
        Intent intent = new Intent(this, PotenciaActivity.class);
        intent.putExtra("boton", btnpotencia.getText().toString());
        startActivity(intent);
    }
}