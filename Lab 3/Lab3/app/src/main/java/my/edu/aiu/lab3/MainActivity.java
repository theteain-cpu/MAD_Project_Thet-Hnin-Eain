package my.edu.aiu.lab3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import javax.script.ScriptEngine;
import javax.script.ScriptException;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private TextView formulaView,resultView;

    private Button btn0,btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9;

    private Button btnC,btnMultiply,btnBracket,btnPower,btnDivide,btnMinus,btnPlus,btnEqual,btnDot;

    private String workingValue = "";

    private String formulaValue ="";

    private String tempValue = "";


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

        formulaView = findViewById(R.id.formulaTextView);
                resultView= findViewById(R.id.resultTextView);
                btn0=findViewById(R.id.btn0);
                btn1=findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);
        btn3=findViewById(R.id.btn3);
        btn4=findViewById(R.id.btn4);
        btn5=findViewById(R.id.btn5);
        btn6=findViewById(R.id.btn6);
        btn7=findViewById(R.id.btn7);
        btn8=findViewById(R.id.btn8);
        btn9=findViewById(R.id.btn9);
        btnC=findViewById(R.id.btnC);
        btnMultiply=findViewById(R.id.btnMultiply);
        btnBracket=findViewById(R.id.btnBracket);
        btnPower=findViewById(R.id.btnPower);
        btnDivide=findViewById(R.id.btnDivide);
        btnMinus=findViewById(R.id.btnMinus);
        btnPlus=findViewById(R.id.btnPlus);
        btnEqual=findViewById(R.id.btnEqual);
        btnDot=findViewById(R.id.btnDot);


        btn0.setOnClickListener(MainActivity.this);
        btn1.setOnClickListener(MainActivity.this);
        btn2.setOnClickListener(MainActivity.this);
        btn3.setOnClickListener(MainActivity.this);
        btn4.setOnClickListener(MainActivity.this);
        btn5.setOnClickListener(MainActivity.this);
        btn6.setOnClickListener(MainActivity.this);
        btn7.setOnClickListener(MainActivity.this);
        btn8.setOnClickListener(MainActivity.this);
        btn9.setOnClickListener(MainActivity.this);
        btnC.setOnClickListener(MainActivity.this);
        btnMultiply.setOnClickListener(MainActivity.this);
        btnBracket.setOnClickListener(MainActivity.this);
        btnPower.setOnClickListener(MainActivity.this);
        btnDivide.setOnClickListener(MainActivity.this);
        btnMinus.setOnClickListener(MainActivity.this);
        btnPlus.setOnClickListener(MainActivity.this);
        btnEqual.setOnClickListener(MainActivity.this);
        btnDot.setOnClickListener(MainActivity.this);


    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn0) {
            setNumberValue("0");
        }
        if (v.getId() == R.id.btn1) {
            setNumberValue("1");
        }
        if (v.getId() == R.id.btn2) {
            setNumberValue("2");
        }
        if (v.getId() == R.id.btn3) {
            setNumberValue("3");
        }
        if (v.getId() == R.id.btn4) {
            setNumberValue("4");
        }
        if (v.getId() == R.id.btn5) {
            setNumberValue("5");
        }
        if (v.getId() == R.id.btn6) {
            setNumberValue("6");
        }
        if (v.getId() == R.id.btn7) {
            setNumberValue("7");
        }
        if (v.getId() == R.id.btn8) {
            setNumberValue("8");
        }
        if (v.getId() == R.id.btn9) {
            setNumberValue("9");
        }
        if (v.getId() == R.id.btnC) {
            formulaView.setText("");
            resultView.setText("");
            tempValue="";
        }
        if (v.getId() == R.id.btnMultiply) {
            setNumberValue("*");
        }
        if (v.getId() == R.id.btnBracket) {
            setNumberValue("()");
        }
        if (v.getId() == R.id.btnPower) {
            setNumberValue("^");
        }
        if (v.getId() == R.id.btnDivide) {
            setNumberValue("/");
        }
        if (v.getId() == R.id.btnMinus) {
            setNumberValue("-");
        }
        if (v.getId() == R.id.btnPlus) {
            setNumberValue("+");
        }
        if (v.getId() == R.id.btnEqual) {
            ScriptEngine engine = new ScriptEngineManager().getEngineByName ("rhino");
           Double result = null;

            try {
                result =(double) engine.eval(tempValue);
            } catch (ScriptException e) {
                throw new RuntimeException(e);
            }

//           try {
//               result =(double) engine.eval(tempValue);
//           }catch (ScriptException ex){
//               Toast.makeText(MainActivity.this,"Invalid Calculation",Toast.LENGTH_SHORT)
//               .show();
//           }

           if (result != null){
               resultView.setText(String.valueOf(result.doubleValue()));
           }
           
        }
        if (v.getId() == R.id.btnDot) {
            setNumberValue(".");
        }
    }

    private void setNumberValue(String givenInputValue){
        tempValue = tempValue + givenInputValue;
        formulaView.setText(tempValue);

    }
}