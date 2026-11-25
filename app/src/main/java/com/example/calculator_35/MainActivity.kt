package com.example.calculator_35

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView //แสดงตัวเลขตัวแรก
    private var current = "" //ค่าที่กำลังพิมพ์อยู่
    private var operator = "" //เครื่องหมายที่เลือก
    private var firstNumber = 0.0 //ตัวเลขแรก
    private var secondNumber = 0.0 //ตัวเลชมี่สอง
    private var result = 0.0 //เก็บผลลัพในการคำนวณ
    private var isNewOperation = true //ใช้รีเซ้ท เมื่อเริ่มคำนวณใหม่

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // เชิ่อม textview เข้ากับ layout
        display = findViewById(R.id.txtDisplay)

        val numberButton = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9,
        )
        // กำหนด event ให้ปุ่มตัวเลขทุกปุ่ม
        for (id in numberButton) {
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        // เชิ่อมโยงปุ่มคำนวณ
        findViewById<Button>(R.id.btnplus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnx).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnlob).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }

        findViewById<Button>(R.id.btnres).setOnClickListener { caculateResult() }
        findViewById<Button>(R.id.btnAc).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btndot).setOnClickListener { appDot() }
        findViewById<Button>(R.id.btnminus).setOnClickListener { toggleSign() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { backSpace() }

    }

    private fun numberClicked(value: String){
    if (isNewOperation) {
        display.text = ""
        isNewOperation = false
        }
        current += value
        display.text = current

    }
    private fun operatorClicked(op: String){
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble()
            current = ""
            operator = op
            isNewOperation = true
        }
    }
    private fun caculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            when (operator) {
                "+" -> result = firstNumber + secondNumber
                "-" -> result = firstNumber - secondNumber
                "*" -> result = firstNumber * secondNumber
                "%" -> result = firstNumber % secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                else -> 0.0
            }
            display.text = if (result.isNaN()) "Cannot divide by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }
    private fun clearAll() {
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOperation = true
    }
    private fun appDot(){
        if(!current.contains(".")){
            if(current.isEmpty()) current = "0"//ถ้ายังไม่มีเลข ให้ขึ้นต้นด้วย 0
            current += "."
            display.text = current
        }
    }
    //ฟังก์ชั่นของปุ่ม  toogle sign สลับคำ
    private  fun toggleSign(){
        if (current.isNotEmpty() && current != "0"){
            current = if (current.startsWith("-")) {
                current.substring(1)
            }else{
                "-$current"
            }
            display.text = current
        }
    }
    //ฟังชั่นลบที่ละตัว
    private fun backSpace(){
        //ถ้าจอกำลังแสดงผลลัพอยู่ จะไม่ให้ลบทีละตัว
        if (isNewOperation) return
        if (current.isNotEmpty()){
            current = current.dropLast(1)//ตัดตัวสุดท้ายออก1ตัว
            if (current == "-"|| current.isEmpty()){
                current = ""
                display.text = "0"
            }else{
                display.text = current
            }
        }
    }
}