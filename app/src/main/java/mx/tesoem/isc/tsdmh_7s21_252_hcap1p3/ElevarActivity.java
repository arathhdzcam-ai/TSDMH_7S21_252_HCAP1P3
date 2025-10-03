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

public class ElevarActivity extends AppCompatActivity {
    EditText mostrar, mostrar2;
    Button btnra;
    TextView resultado;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_elevar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mostrar = findViewById(R.id.mostrar);
        mostrar2 = findViewById(R.id.mostrar2);
        btnra = findViewById(R.id.btnra);
        resultado = findViewById(R.id.resultado);
    }

    public void OnClickelevar(View v) {
        try {
            double num = Double.parseDouble(mostrar.getText().toString());
            if (num >= 0) {
                double raiz = Math.sqrt(num);
                String cadena = "Raíz = " + raiz;
                resultado.setText(cadena);
            } else {
                resultado.setText("No se puede calcular la raíz de un número negativo");
            }
        } catch (NumberFormatException e) {
            resultado.setText("Entrada inválida");
        }
    }
}
