package org.example;

import java.util.List;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        try {
//            MyConnection myConnection = new MyConnection();
//            Connection conn = myConnection.getConn();
//            System.out.println(conn);

            EmployeeRepository employeeRepository = new EmployeeRepository();
            List<EmployeeDTO> result = employeeRepository.getEmployees(10);

            result.forEach((item) -> {
                String str = String.format("%d: %s", item.getEmpId(), item.getName());
                System.out.println(str);
            });
            System.out.println("----------------------------------------------");

            result = employeeRepository.getEmployeesLimit(3);
            result.forEach((item) -> {
                String str = String.format("%d: %s", item.getEmpId(), item.getName());
                System.out.println(str);
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}