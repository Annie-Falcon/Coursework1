public class Main {
    public static void main(String[] args) {
        EmployeeBook employeeBook1 = new EmployeeBook();
        employeeBook1.isAddEmployee(new Employee("Архонов Степан Витальевич", 1, 350));
        employeeBook1.isAddEmployee(new Employee("Воронин Анатолий Сергеевич", 1, 400));
        employeeBook1.isAddEmployee(new Employee("Лужина Марья Олеговна", 2, 390));
        employeeBook1.isAddEmployee(new Employee("Мохов Тарас Игнатьевич", 2, 150));
        employeeBook1.isAddEmployee(new Employee("Морина Ольга Юрьевна", 2, 380));
        employeeBook1.isAddEmployee(new Employee("Корсаков Дмитрий Владимирович", 1, 120));
        employeeBook1.isAddEmployee(new Employee("Агапова Елена Михаиловна", 1, 250));
        employeeBook1.isAddEmployee(new Employee("Прохорова Наталья Игоревна", 1, 410));
        employeeBook1.isAddEmployee(new Employee("Сушкин Максим Александрович", 2, 170));
        employeeBook1.isAddEmployee(new Employee("Забелина Есения Андреевна", 2, 400));
        employeeBook1.isAddEmployee(new Employee("Душин Савелий Арсеньевич", 1, 230));

        System.out.println(" ");
        employeeBook1.printList();
        System.out.println(" ");
        System.out.println("Средняя заработная плата " + employeeBook1.averageSalary());
        System.out.println(" ");
        employeeBook1.indexSalaryDepart(1, 20);
        System.out.println(" ");
        employeeBook1.printTaxList("PROPORTIONAL");
        System.out.println(" ");
        employeeBook1.printTaxList("PROGRESSIVE");
        System.out.println(" ");
        employeeBook1.lookBiggerSalary(1, 350);
        System.out.println(" ");
        System.out.println(employeeBook1.getEmployeeId(3));
        System.out.println(" ");
        employeeBook1.printPartList(300, 5);
        System.out.println(" ");
        Employee employee1 = new Employee("Душин Савелий Арсеньевич", 1, 380);
        employee1.printShortInfo();
        System.out.println("Наличие в списке такого сотрудника: " + employeeBook1.isEquals(employee1));
    }
}