package mx.tesoem.isc.tsdmh_7s21_252_hcap1p3;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PotenciaActivity extends AppCompatActivity {
    EditText mostrar, mostrar2;
    Button btnpotencia;
    TextView resultado;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_potencia);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mostrar = findViewById(R.id.mostrar);
        mostrar2 = findViewById(R.id.mostrar2);
        btnpotencia = findViewById(R.id.btnpotencia);
        resultado = findViewById(R.id.resultado);
    }
    public void OnClickpotencia(View v) {
        try {
            String baseStr = mostrar.getText().toString();
            String expStr = mostrar2.getText().toString();

            if (!baseStr.isEmpty() && !expStr.isEmpty()) {
                double base = Double.parseDouble(baseStr);
                double exponente = Double.parseDouble(expStr);
                double resultadoPotencia = Math.pow(base, exponente);

                resultado.setText("Potencia = " + resultadoPotencia);
            } else {
                resultado.setText("Por favor ingresa ambos números");
            }
        } catch (NumberFormatException e) {
            resultado.setText("Entrada inválida. Usa solo números.");
        }
    }
}