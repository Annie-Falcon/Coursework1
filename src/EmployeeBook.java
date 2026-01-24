public class EmployeeBook {
    private final Employee[] list;

    public EmployeeBook() {
        this.list = new Employee[10];
    }

    // Метод добавления сотрудника в список
    public boolean addEmployee(Employee employee) {
        boolean isAdd = false;
        for (int i = 0; i < list.length; i++) {
            if (list[i] == null) {
                list[i] = employee;
                isAdd = true;
                break;
            }
        }
        return isAdd;
    }

    // Метод добавления сотрудника в список с выводом результата
    public void isAddEmployee(Employee employee) {
        if (this.addEmployee(employee)) {
            System.out.println(employee.getFio() + " добавлен в список сотрудников");
        } else {
            System.out.println("Невозможно добавить " + employee.getFio() + ". Список сотрудников переполнен!");
        }
    }

    // Проверка пустого списка
    private boolean isEmptyList() {
        for (Employee employee : list) {
            if (employee != null) {
                return false;
            }
        }
        return true;
    }

    // метод для получения сотрудника по id
    public Employee getEmployeeId(int id) {
        for (Employee employee : list) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    // вывод списка всех сотрудников со всеми данными о них
    public void printList() {
        if (isEmptyList()) {
            System.out.println("Список сотрудников пуст");
        } else {
            System.out.println("Список сотрудников:");
            for (final Employee current : list) {
                if (current != null) {
                    System.out.println(current);
                }
            }
        }
    }

    // средняя заработная плата по списку сотрудников
    public int averageSalary() {
        int kolEmployee = 0;
        int allSalary = 0;
        int aveSalary = 0;
        if (!(isEmptyList())) {
            for (final Employee current : list) {
                if (current == null) {
                    break;
                }
                kolEmployee++;
                allSalary = allSalary + current.getSalary();
            }
            if (kolEmployee != 0) {
                aveSalary = allSalary / kolEmployee;
            }
        }
        return aveSalary;
    }

    // налог по сотруднику
    public int setTax(int salary, String typeTax) {
        int tax = 0;
        switch (typeTax) {
            case "PROPORTIONAL":
                tax = (int) (salary * 0.13f);
                break;
            case "PROGRESSIVE":
                if (salary > 350) {
                    tax = (int) (salary * 0.21f);
                } else if (salary > 150) {
                    tax = (int) (salary * 0.17f);
                } else {
                    tax = (int) (salary * 0.13f);
                }
                break;
        }
        return tax;
    }

    // вывод налогов по всем сотрудникам
    public void printTaxList(String typeTax) {
        if (isEmptyList()) {
            System.out.println("Список сотрудников пуст");
        } else {
            System.out.println("Список налогов сотрудников типа: " + typeTax);
            for (final Employee current : list) {
                if (current != null) {
                    System.out.println(current + ", налог:" + setTax(current.getSalary(), typeTax));
                }
            }
        }
    }

    // индексация ЗП по отделу
    public void indexSalaryDepart(int depart, int procIndex) {
        for (final Employee current : list) {
            if (current == null || current.getDepart() != depart) {
                continue;
            }
            current.setSalary((int) (current.getSalary() * (1 + (float) procIndex / 100)));
        }
        System.out.println("Заработная плата по отделу " + depart + " проиндексирована на " + procIndex + "%");
    }

    // первый сотрудник отдела с зарплатой больше указанной
    public void lookBiggerSalary(int depart, int salary) {
        boolean isNotLook = true;
        for (int i = 0; i < list.length; i++) {
            if (list[i] != null && list[i].getDepart() == depart && list[i].getSalary() > salary) {
                System.out.println("Найден сотрудник отдела " + depart + " под номером " + (i + 1) + " с ЗП больше " + salary + ":");
                list[i].printShortInfo();
                isNotLook = false;
                break;
            }
        }
        if (isNotLook) {
            System.out.println("Сотрудник с заработной платой больше  " + salary + " в отделе " + depart + " не найден");
        }
    }

    // первые employeeNumber сотрудников с зарплатой меньше wage
    public void printPartList(int wage, int employeeNumber) {
        if (isEmptyList()) {
            System.out.println("Список сотрудников пуст");
        } else if (employeeNumber < 1 || employeeNumber > 10) {
            System.out.println("Количество сотрудников для вывода задано неверно");
        } else {
            System.out.println("Список " + employeeNumber + " сотрудников c ЗП меньше " + wage + ":");
            int i = 0;
            while (employeeNumber > 0) {
                if (list[i].getSalary() < wage) {
                    list[i].printShortInfo();
                    employeeNumber--;
                }
                i++;
                if (i > 9) {
                    break;
                }
            }
        }
    }

    // Наличие сотрудника в массиве с точки зрения бухгалтерского учета (по зарплате)
    public boolean isEquals(Employee employee1) {
        if (employee1 != null) {
            for (Employee employee : list) {
                if (employee != null && employee.equals(employee1)) {
                    return true;
                }
            }
        }
        return false;
    }
}
