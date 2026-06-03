package com.example.test

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.floor
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим все поля
        val billInput = findViewById<EditText>(R.id.etBill)
        val percentInput = findViewById<EditText>(R.id.etTipPercent)
        val peopleInput = findViewById<EditText>(R.id.etPeople)
        val radioGroup = findViewById<RadioGroup>(R.id.rgRounding)
        val calcButton = findViewById<Button>(R.id.btnCalc)
        val resultText = findViewById<TextView>(R.id.tvResult)

        // Что будет при нажатии на кнопку
        calcButton.setOnClickListener {

            // Получаем текст из полей
            val billString = billInput.text.toString()
            val percentString = percentInput.text.toString()
            val peopleString = peopleInput.text.toString()

            // Проверка: сумма счета не пустая
            if (billString.isEmpty()) {
                resultText.text = "Ошибка: Введите сумму счета"
                return@setOnClickListener
            }

            // Преобразуем в числа
            val bill = billString.toDouble()
            var percent = 15  // значение по умолчанию
            var people = 1    // значение по умолчанию

            // Если поле процента не пустое, берем его значение
            if (percentString.isNotEmpty()) {
                percent = percentString.toInt()
            }

            // Если поле количества не пустое, берем его значение
            if (peopleString.isNotEmpty()) {
                people = peopleString.toInt()
            }

            // Проверка: сумма счета положительная
            if (bill <= 0) {
                resultText.text = "Ошибка: Сумма счета должна быть больше 0"
                return@setOnClickListener
            }

            // Проверка: процент от 5 до 30
            if (percent < 5 || percent > 30) {
                resultText.text = "Ошибка: Процент чаевых от 5 до 30"
                return@setOnClickListener
            }

            // Проверка: количество человек от 1 до 20
            if (people < 1 || people > 20) {
                resultText.text = "Ошибка: Количество человек от 1 до 20"
                return@setOnClickListener
            }

            // Считаем чаевые
            var tip = bill * percent / 100

            // Округляем в зависимости от выбора
            when (radioGroup.checkedRadioButtonId) {
                R.id.rbDown -> tip = floor(tip)             // в меньшую сторону
                R.id.rbUp -> tip = ceil(tip)                // в большую сторону
                R.id.rbNearest -> tip = tip.toInt().toDouble()  // до целого
            }

            // Считаем общую сумму
            val total = bill + tip

            // Считаем на каждого человека
            val perPerson = total / people

            // Форматируем с 2 знаками после запятой
            val tipFormatted = String.format("%.2f", tip)
            val totalFormatted = String.format("%.2f", total)
            val perPersonFormatted = String.format("%.2f", perPerson)

            // Выводим результат
            resultText.text = """
                |Чаевые: $tipFormatted ₽
                |Общая сумма: $totalFormatted ₽
                |На каждого: $perPersonFormatted ₽
            """.trimMargin()
        }
    }
}