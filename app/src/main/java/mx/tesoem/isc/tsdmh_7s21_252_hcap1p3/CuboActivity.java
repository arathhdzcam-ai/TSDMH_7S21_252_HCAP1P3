package mx.tesoem.isc.tsdmh_7s21_252_hcap1p3;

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

public class CuboActivity extends AppCompatActivity {
    EditText mostrar, mostrar2;
    Button  btncu;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cubo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btncu = findViewById(R.id.btncu);
        mostrar = findViewById(R.id.mostrar);
        mostrar2 = findViewById(R.id.mostrar2);
        resultado = findViewById(R.id.resultado);
    }

    public void OnClickcubo(View v) {
        try {
            String nStr = mostrar.getText().toString().trim(); // n viene de mostrar2

            if (!nStr.isEmpty()) {
                double n = Double.parseDouble(nStr);
                double cuadrado = n * n; // También puedes usar Math.pow(n, 2)
                resultado.setText("n² = " + cuadrado);
            } else {
                resultado.setText("Ingresa un número para n");
            }
        } catch (NumberFormatException e) {
            resultado.setText("Entrada inválida. Usa solo números.");
        }
    }
}