import java.util.TreeSet;

public class SetTest {

    public static void main(String[] args) {
//        Emp empA = new Emp(1, "Akash");
//        Emp empB = new Emp(1, "Akash");

//        Set<Emp> empSet = new HashSet<Emp>();



    Employee1 empA = new Employee1(1,"Akash");
    Employee1 empB = new Employee1(3,"Utpal");
    Employee1 empC = new Employee1(4,"Nirmalya");
    Employee1 empD = new Employee1(2,"Niraj");
    Employee1 empE = new Employee1(7,"Niraj");


        Employee2 emp1 = new Employee2(1,"Akash");
        Employee2 emp2 = new Employee2(3,"Utpal");
        Employee2 emp3 = new Employee2(4,"Nirmalya");
        Employee2 emp4 = new Employee2(2,"Niraj");
        Employee2 emp5 = new Employee2(7,"Niraj");


        TreeSet<Employee1> empSet = new TreeSet<>();
        TreeSet<Employee2> empSet2 = new TreeSet<>(Employee2.cmp);
        empSet.add(empA);
        empSet.add(empB);
        empSet.add(empC);
        empSet.add(empD);
        empSet.add(empE);

        empSet2.add(emp1);
        empSet2.add(emp2);
        empSet2.add(emp3);
        empSet2.add(emp4);
        empSet2.add(emp5);


        System.out.println("Comparing using Comparable");
        for (Employee1 emp : empSet) {

            System.out.println(emp.getId() +":"+ emp.getName() );
        }
        System.out.println("Comparing using Comparator");
        for (Employee2 emp : empSet2) {

            System.out.println(emp.getId() +":"+ emp.getName() );
        }



//        System.out.println(empSet.size());

    }
}
