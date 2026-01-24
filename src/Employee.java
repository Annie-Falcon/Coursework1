public class Employee {
    private final int id;
    private final String fio;
    private final int depart;
    private int salary;
    private static int counter = 1;

    public Employee(String fio, int depart, int salary) {
        this.id = counter;
        this.fio = fio;
        this.depart = depart;
        this.salary = salary;
        counter++;
    }

    public int getId() {
        return this.id;
    }

    public String getFio() {
        return this.fio;
    }

    public int getDepart() {
        return this.depart;
    }

    public int getSalary() {
        return this.salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        return "id " + this.id + ", имя " + this.fio + ", отдел " + this.depart + ", ЗП " + this.salary;
    }

    public void printShortInfo() {
        System.out.println(this.fio + " " + this.salary);
    }
}
