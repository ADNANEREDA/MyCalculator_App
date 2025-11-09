package com.example.mycalculatrice;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class Calculator extends AppCompatActivity implements View.OnClickListener {

    TextView resultTv, solutionTv;
    private View rootView;
    MaterialButton buttonC, buttonBrackOpen, buttonBrackClose;
    MaterialButton buttonDivide, buttonMultiply, buttonPlus, buttonMinus, buttonEquals;
    MaterialButton button0, button1, button2, button3, button4, button5, button6, button7, button8, button9;
    MaterialButton buttonAC, buttonDot;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);
        rootView = findViewById(R.id.linearLayout);
        resultTv = findViewById(R.id.result_tv);
        solutionTv = findViewById(R.id.solution_tv);


        // C/AC/Parenthèses
        buttonC = findViewById(R.id.button_c);
        buttonAC = findViewById(R.id.button_ac);
        buttonBrackOpen = findViewById(R.id.button_open_barcket);
        buttonBrackClose = findViewById(R.id.button_close_barcket);

        // Opérateurs
        buttonDivide = findViewById(R.id.button_divide);
        buttonMultiply = findViewById(R.id.button_multiply);
        buttonPlus = findViewById(R.id.button_plus);
        buttonMinus = findViewById(R.id.button_minus);
        buttonEquals = findViewById(R.id.button_equals);

        // Nombres
        buttonDot = findViewById(R.id.button_dot);
        button0 = findViewById(R.id.button_0);
        button1 = findViewById(R.id.button_1);
        button2 = findViewById(R.id.button_2);
        button3 = findViewById(R.id.button_3);
        button4 = findViewById(R.id.button_4);
        button5 = findViewById(R.id.button_5);
        button6 = findViewById(R.id.button_6);
        button7 = findViewById(R.id.button_7);
        button8 = findViewById(R.id.button_8);
        button9 = findViewById(R.id.button_9);

        // --- Utilisation de la méthode assignId pour ajouter les OnClickListeners ---
        // On n'a plus besoin d'assignId pour la liaison, seulement pour l'écouteur.
        // Utilisation d'une nouvelle méthode 'setListener' pour plus de clarté et de sécurité.

        setListener(buttonC);
        setListener(buttonAC);
        setListener(buttonBrackOpen);
        setListener(buttonBrackClose);
        setListener(buttonDivide);
        setListener(buttonMultiply);
        setListener(buttonPlus);
        setListener(buttonMinus);
        setListener(buttonEquals);
        setListener(buttonDot);
        setListener(button0);
        setListener(button1);
        setListener(button2);
        setListener(button3);
        setListener(button4);
        setListener(button5);
        setListener(button6);
        setListener(button7);
        setListener(button8);
        setListener(button9);

        // Le code du onCreate est maintenant propre et sûr contre les NullPointerExceptions (si les IDs existent).
    }

    // Nouvelle méthode simplifiée pour ajouter le listener
    void setListener(MaterialButton btn) {
        // Ajout d'une vérification de sécurité contre les IDs non trouvés dans le XML
        if (btn != null) {
            btn.setOnClickListener(this);
        }
    }@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mclculator_menu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.calc_standard) {
            Snackbar.make(rootView, "Calculatrice standard", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Snackbar.make(rootView, "Opération annulée", Snackbar.LENGTH_LONG)
                                    .setTextColor(Color.RED)
                                    .setBackgroundTint(Color.YELLOW)
                                    .show();
                        }
                    })
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.calc_scientifique) {
            Snackbar.make(rootView, "Calculatrice scientifique", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Snackbar.make(rootView, "Opération annulée", Snackbar.LENGTH_LONG)
                                    .setTextColor(Color.RED)
                                    .setBackgroundTint(Color.YELLOW)
                                    .show();
                        }
                    })
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.calc_graphique) {
            Snackbar.make(rootView, "Calculatrice graphique", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.calc_programmeur) {
            Snackbar.make(rootView, "Calculatrice programmeur", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.conv_devise) {
            Snackbar.make(rootView, "Convertisseur de devises", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.conv_volume) {
            Snackbar.make(rootView, "Convertisseur de volume", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.conv_longueur) {
            Snackbar.make(rootView, "Convertisseur de longueur", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.conv_poids_masse) {
            Snackbar.make(rootView, "Convertisseur de poids et masse", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.conv_temperature) {
            Snackbar.make(rootView, "Convertisseur de température", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", v -> Snackbar.make(rootView, "Annulée", Snackbar.LENGTH_SHORT).show())
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Ancien assignId supprimé car non utilisé pour la liaison des vues

    // La méthode onClick est correcte pour la logique
    @SuppressLint("SetTextI18n")
    public void onClick(View view) {
        // ... (votre logique de calcul est correcte ici)
        MaterialButton button = (MaterialButton) view;
        String butoonText = button.getText().toString();
        String dataToCalculate = solutionTv.getText().toString();

        if (butoonText.equals("AC")) {
            solutionTv.setText("0");
            resultTv.setText("");
            return;
        }
        if (butoonText.equals("=")) {
            String finalResult = getResult(dataToCalculate);
            if (!finalResult.equals("Err")) {
                resultTv.setText(finalResult);
                solutionTv.setText(finalResult);
            } else {
                resultTv.setText("Erreur");
                solutionTv.setText("0");
            }
            return;
        }
        if (butoonText.equals("C")) {
            if (dataToCalculate.length() > 1) {
                dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
            } else {
                dataToCalculate = "0";
            }
        }
        else {
            boolean isOperator = butoonText.equals("/") || butoonText.equals("*") || butoonText.equals("+") || butoonText.equals("-") || butoonText.equals(".");

            if (dataToCalculate.equals("0") && !isOperator) {
                dataToCalculate = butoonText;
            }
            else {
                dataToCalculate = dataToCalculate + butoonText;
            }
        }
        solutionTv.setText(dataToCalculate);
    }

    // La méthode getResult est correcte pour la logique
    String getResult(String data) {
        try {
            Context context = Context.enter();
            context.setOptimizationLevel(-1);
            Scriptable scriptable = context.initStandardObjects();
            String finalResult = context.evaluateString(scriptable, data, "SourceName", 1, null).toString();
            if (finalResult.endsWith(".0")) {
                finalResult = finalResult.replace(".0", "");
            }
            return finalResult;
        } catch (Exception e) {
            return "Err";
        }

    }
}