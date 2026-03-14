package com.example.laba3part2;


import android.os.Bundle;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Импорт всех созданных классов
import com.example.laba3part2.domain.Employee;
import com.example.laba3part2.domain.Admin;
import com.example.laba3part2.domain.Director;
import com.example.laba3part2.domain.Engineer;
import com.example.laba3part2.domain.Manager;

public class EmployeeTest extends AppCompatActivity {

    private static final String TAG = "EmployeeTest";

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

        // Создание объектов созданных классов
        Engineer eng = new Engineer(101, "Jane Smith", "012-34-5678", 120_345.27);
        Manager mgr = new Manager(207, "Barbara Johnson", "054-12-2367", 109_501.36, "US Marketing");
        Admin adm = new Admin(304, "Bill Munroe", "108-23-2367", 75_002.34);
        Director dir = new Director(12, "Susan Wheeler", "099-45-2340", 120_567.36, "Global Marketing", 1_000_000.00);

        // Отображение данных созданных объектов
        printEmployee(eng);
        printEmployee(mgr);
        printEmployee(adm);
        printEmployee(dir);

        // Дополнительно можно вывести специфичные для подклассов поля
        Log.d(TAG, "=== Дополнительная информация ===");
        Log.d(TAG, "Manager Department: " + mgr.getDeptName());
        Log.d(TAG, "Director Department: " + dir.getDeptName());
        Log.d(TAG, "Director Budget: $" + dir.getBudget());
    }

    // Статический метод отображения данных объекта Employee
    private static void printEmployee(Employee emp) {
        Log.d(TAG, "=== Employee Information ===");
        Log.d(TAG, "Employee ID: " + emp.getEmpId());
        Log.d(TAG, "Employee Name: " + emp.getName());
        Log.d(TAG, "Employee Soc Sec # " + emp.getSsn());
        Log.d(TAG, "Employee salary: $" + emp.getSalary());

        // Проверка типа объекта для вывода дополнительной информации
        if (emp instanceof Manager) {
            Manager mgr = (Manager) emp;
            Log.d(TAG, "Department: " + mgr.getDeptName());

            if (emp instanceof Director) {
                Director dir = (Director) emp;
                Log.d(TAG, "Budget: $" + dir.getBudget());
            }
        }
    }
}