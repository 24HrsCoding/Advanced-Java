package AdvanceJava;

class Employee{
    int empId;
    String empName;
    int salary;
    // default constructor
    Employee(int empId,String empName,int salary){
        this.empId=empId;
        this.empName=empName;
        this.salary=salary;
    }
    // copy constructor
    Employee(Employee e){
        this.empId=e.empId;
        this.empName=e.empName;
        this.salary=e.salary;
    }
    void display(){
        System.out.println("empId"+empId+" "+ "empName"+empName+" "+"salary"+salary);
    }

    public static void main(String[] args) {
        Employee e1= new Employee(2030,"Anmol",2030);
        Employee e2= new Employee(e1);
        e1.display();
        e2.display();

    }
}