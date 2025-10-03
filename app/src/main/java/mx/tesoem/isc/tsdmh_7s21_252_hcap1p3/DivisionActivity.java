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

public class DivisionActivity extends AppCompatActivity {
    EditText mostrar, mostrar2;
    Button  btnd;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_division);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mostrar = findViewById(R.id.mostrar);
        mostrar2 = findViewById(R.id.mostrar2);
        btnd = findViewById(R.id.btnd);
        resultado = findViewById(R.id.resultado);
    }
    public void OnClickdividir(View v) {
        int num1 = Integer.parseInt(mostrar.getText().toString());
        int num2 = Integer.parseInt(mostrar2.getText().toString());
        String cadena = "resultado= " + (num1 / num2);
        resultado.setText(cadena);
    }

}