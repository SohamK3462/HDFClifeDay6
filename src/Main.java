import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
           Employee emp = new Employee("dev",2,"Sham",787822);
        Employee emp1 = new Employee("it",3,"Soham",78822);
        Employee emp2= new Employee("admin",4,"Av",782);

        HashMap<Integer,Employee> map = new HashMap<>();

        map.put(101,emp);
        map.put(102,emp1);
        map.put(103,emp2);

        System.out.println(map.get(101));

        List<Employee> list = new ArrayList<>();
        list.add(emp);
        list.add(emp1);
        list.add(emp2);

        ListIterator listIterator = list.listIterator(list.size());



        while (listIterator.hasPrevious())
        {

            System.out.println(listIterator.previous());
        }

        HashSet<Employee> sett = new HashSet<>();
        sett.add(emp);
        sett.add(emp1);
        sett.add(emp2);

        System.out.println(sett);


        PriorityQueue<Employee> pq = new PriorityQueue<>();
        pq.add(emp);
        pq.add(emp1);
        pq.add(emp2);
        while(!pq.isEmpty())
        {
            System.out.println(pq.poll());
        }


        ArrayDeque<Employee> empDq = new ArrayDeque<>();
        empDq.add(emp1);
        empDq.add(emp2);
        empDq.add(emp);

        System.out.println(empDq);
    }
}