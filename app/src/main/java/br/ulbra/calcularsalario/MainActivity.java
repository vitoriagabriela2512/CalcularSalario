package br.ulbra.calcularsalario;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edsalario;
    RadioGroup rgopcoes;
    Button btcalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edsalario = findViewById(R.id.edsalario);
        rgopcoes = findViewById(R.id.rgopcoes);
        btcalcular = findViewById(R.id.btcalcular);

        btcalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // Verifica se o campo está vazio
                if (edsalario.getText().toString().isEmpty()) {

                    AlertDialog.Builder erro =
                            new AlertDialog.Builder(MainActivity.this);

                    erro.setTitle("Erro");
                    erro.setMessage("Digite um salário!");
                    erro.setNeutralButton("OK", null);
                    erro.show();

                    return;
                }

                double salario = Double.parseDouble(
                        edsalario.getText().toString()
                );

                int op = rgopcoes.getCheckedRadioButtonId();

                // Verifica se selecionou opção
                if (op == -1) {

                    AlertDialog.Builder erro =
                            new AlertDialog.Builder(MainActivity.this);

                    erro.setTitle("Erro");
                    erro.setMessage("Selecione um percentual!");
                    erro.setNeutralButton("OK", null);
                    erro.show();

                    return;
                }

                double novo_salario = 0;

                if (op == R.id.rb40) {

                    novo_salario = salario + (salario * 0.40);

                } else if (op == R.id.rb45) {

                    novo_salario = salario + (salario * 0.45);

                } else if (op == R.id.rb50) {

                    novo_salario = salario + (salario * 0.50);

                }

                AlertDialog.Builder dialogo =
                        new AlertDialog.Builder(MainActivity.this);

                dialogo.setTitle("Novo Salário");

                dialogo.setMessage(
                        "Seu novo salário é: R$ " + novo_salario
                );

                dialogo.setNeutralButton("OK", null);

                dialogo.show();
            }
        });
    }
}