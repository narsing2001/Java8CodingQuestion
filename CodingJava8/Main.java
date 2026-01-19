package org.example;


import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", "IT", 60000, 30, "Female",
                        LocalDate.of(2020, 3, 15)),

                new Employee(2, "Bob", "HR", 45000, 28, "Male",
                        LocalDate.of(2019, 7, 10)),

                new Employee(3, "Charlie", "IT", 80000, 35, "Male",
                        LocalDate.of(2018, 1, 5)),

                new Employee(4, "David", "Finance", 70000, 40, "Male",
                        LocalDate.of(2016, 9, 20)),

                new Employee(5, "Eva", "HR", 50000, 25, "Female",
                        LocalDate.of(2022, 6, 1)),

                new Employee(6, "Frank", "IT", 90000, 45, "Male",
                        LocalDate.of(2015, 11, 12)),

                new Employee(7, "Grace", "Finance", 65000, 32, "Female",
                        LocalDate.of(2021, 4, 18)),

                new Employee(8, "Helen", "IT", 55000, 27, "Female",
                        LocalDate.of(2023, 2, 10)),

                // 🔁 Duplicate record
                new Employee(3, "Charlie", "IT", 80000, 35, "Male",
                        LocalDate.of(2018, 1, 5))

        );
                //1.counting the number of employee
                System.out.println("total no of employees:"+employees.stream().count());

                //2.number of employees per department
               System.out.println("employess per department:");
               employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()))
                            .forEach((k,v)-> System.out.println(k+":"+v));


              //3 highest paid salary
              employees.stream().max(Comparator.comparing(Employee::getSalary)).ifPresent((e)->System.out.println("highest paid:"+e));


             //4.lowest paid salary
             employees.stream().min(Comparator.comparing(Employee::getSalary)).ifPresent(e->System.out.println("lowest salary:"+e));


             //5.average salary-1
             double avgSalary=employees.stream().collect(Collectors.averagingDouble(Employee::getSalary));
             System.out.println("averaging salary method-1:"+avgSalary);


             // average salary-2
             double avgDouble1=employees.stream().mapToDouble(Employee::getSalary).average().getAsDouble();
             System.out.println("averaging salary method-2:"+avgDouble1);


            //6.averaging salary by department
            employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary))).forEach((k,v)->System.out.println(k+":"+v));


            //7.employee earning more than 6000
        System.out.println("employee earning more than 6000:");
        employees.stream().filter(e->e.getSalary()>60000).forEach(System.out::println);


     //8.sort employee by salary descending
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);


        //9.group employees by gender----------------------------------------------------------------------------------------------------------------------------
        System.out.println("grouping employee by gender:");
        employees.stream().collect(Collectors.groupingBy(Employee::getGender)).forEach((k,v)->System.out.println(k+":"+v));


        //10.Department with maximum employee
        employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(e->System.out.println("department with the maximum employee:"+e.getKey()));


        //11. employee with  second highest salary
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().ifPresent(e-> System.out.println("second highest salary pf the employee:"+e));


        //12.partition employee by salary>60000
        employees.stream().collect(Collectors.partitioningBy(e->e.getSalary()>60000)).forEach((k,v)->System.out.println(k+":"+v));


        //13.total salary paid
        double totalSalary=employees.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println("total/sum of salary:"+totalSalary);


        //14.youngest employee
        employees.stream().min(Comparator.comparing(Employee::getAge)).ifPresent(e-> System.out.println("youngest employee:"+e));


        //15.employee name list
        List<String> empList=employees.stream().map(Employee::getName).toList();
        //List<String> empList=employees.stream().map(Employee::getName).collect(Collectors.toList());
        System.out.println("employee name List:"+empList);

        //find the count of each character in the string using the hashmap------------------------------------------------------------------------------------------------
        String name="narsing";
        Map<Character,Integer> map=new HashMap<>();
        for(char c:name.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> m1:map.entrySet()) {
                if(m1.getValue()>1){
                    System.out.println(m1.getKey()+":"+m1.getValue());
                }
            }

    //count the occurence/frequency of each character in the string------------------------------------------------------------------------------------------------------
        Map<Character,Long>m2=name.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println("grouping map:"+m2);

        // find the first non-repeating character
        Character result = name.chars().mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(c -> c,LinkedHashMap::new, Collectors.counting()))
                        .entrySet().stream()
                        .filter(e -> e.getValue() == 1)
                        .map(Map.Entry::getKey).findFirst().orElse(null);
        System.out.println("first non repeating character:"+result);

        //find the duplicate element using the java8--------------------------------------------------------------------------------------------------------------------
        List<Integer> li=Arrays.asList(1,2,3,2,4,3);
        Set<Integer> duplicate= li.stream()
                                        .collect(Collectors.groupingBy(
                                                               Function.identity(),
                                                               Collectors.counting()
                                                        ))
                .entrySet().stream().filter(e->e.getValue()>1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());
        System.out.println("Duplicate elements are:"+duplicate);

        //find duplicate element using Collections.frequency(list,e)--------------------------------------------------------------------------
        Set <Integer> set= li.stream().filter(e->Collections.frequency(li,e)>1).collect(Collectors.toSet());
        System.out.println(" duplicate element in the set:"+set);


        //map and flatmap difference------------------------------------------------------------------------------
        List<List<Integer>> li1=Arrays.asList(
           Arrays.asList(1,2),
           Arrays.asList(3,4)
        );
        li1.stream().flatMap(l->l.stream()).forEach(System.out::println);

        //find out the even no from list---------------------------------------------------------
        li.stream().filter(n->n%2==0).forEach(System.out::println);

        //find odd number---------------------------------------------
        li.stream().filter(n->n%2!=0).forEach(System.out::println);

        //remove duplicate----------------------------
        li.stream().distinct().forEach(System.out::println);

        //count frequency of the each element-------------------------------
        Map<Integer, Long> count =li.stream().collect(Collectors.groupingBy(c->c,Collectors.counting()));
        for(Map.Entry<Integer, Long> m1:count.entrySet()){
            System.out.println("key-"+m1.getKey()+" occurs--->"+m1.getValue()+":times");
        }

        //find the maximum and minimum value of the two number-------------------------------
        Integer max=li.stream().max(Integer::compare).get();
        System.out.println("maximum value:"+max);

        Integer min=li.stream().min(Integer::compare).get();
        System.out.println("minimum value:"+min);

        //sort the data in asending or descending order sorted() ascending by nature
        li.stream().sorted().forEach(System.out::println);

        //sort the element in descending order-----------------------------------------------------------------------
        li.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //convert list to map---------------------------------------------------------------------------------------------
        Map<Integer,Integer> m3=li.stream().collect(Collectors.toMap(e->e,e->e,(oldValue,newValue)->newValue));
        System.out.println("hashmap m3:"+m3);

        //find first repeating character--------------------------------------------------------------------------------
        String name1="hello friends";
        Character nonrep=name1.chars().mapToObj(c->(char)c)
                         .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
                         .entrySet().stream().filter(e->e.getValue()>1)
                         .map(Map.Entry::getKey).findFirst().orElse(null);
        System.out.println("nonrep:"+nonrep);

        //convert list of the string to the upper or lowercase-------------------------------------
        List<String> lower=Arrays.asList("hello","my","dear","friends");
        List<String> upper=lower.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("uppescase list:"+upper);

        //sum of all using the stream-----------------------------------------------------
        int sum=li.stream().mapToInt(Integer::intValue).sum();
        System.out.println("sum of value:"+sum);
        double average=li.stream().mapToInt(Integer::intValue).average().getAsDouble();
        System.out.println("average value:"+average);

        //partitioning number into even and odd
        List<Integer> num=Arrays.asList(1,2,3,4,5,5,6,4,3,2,6,73,20);

        Map<Boolean,List<Integer>> partion=num.stream().collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println("partioning element according to even and odd:"+partion);

        String department=employees.stream().collect(Collectors.groupingBy(
                                                                         Employee::getDepartment,
                                                                         Collectors.summingDouble(Employee::getSalary))
                                                                       )
                                                              .entrySet().stream().max(Map.Entry.comparingByValue())
                                                              .map(Map.Entry::getKey).orElse(null);
        System.out.println("department:"+department);

        //flatmap with the list of the list-------------------------------------------------------------------------
        List<List<Integer>> listOfLists = List.of(List.of(1, 2), List.of(3, 4), List.of(5));
        System.out.println("nested list:"+listOfLists);
        List<Integer> linearlist=listOfLists.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println("linearlist:"+linearlist);

        //find the employee joined after 2020-12-13---------------------------------------------------------------------
        employees.stream().filter(e->e.getDateOfJoining().isAfter(LocalDate.of(2020,12,13)))
                .forEach(System.out::println);

        //average salary perdepartment--------------------------------------------------------------------
        Map<String, Double> avgSalDept =employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("average salary by department:"+avgSalDept);

        //nth highest salary-------------------------------------------------------------------------

        Scanner sc=new Scanner(System.in);
        System.out.print("enter the nth employee number:");
        int n=sc.nextInt();
        if(n>0 &&n<employees.size()) {
            Employee nthsal = employees.stream().distinct().sorted(Comparator.comparing(Employee::getSalary))
                    .skip(n - 1).findFirst().orElse(null);
            System.out.println("nth salary by department:" + nthsal);
        }

        //find the duplicate employee based on same employee added twice using the Collections.frequency()-----------------------------------------

Set<Employee> duplicate1=employees.stream().filter(e->Collections.frequency(employees,e)>1)
                                           .collect(Collectors.toSet());
        System.out.println("duplicate employee by employee added:");
        duplicate1.forEach(System.out::println);

        //find the duplicate employee based on the id----------------------------------------------------------------------
        System.out.println("find the duplictae employee  by id:");
        Set<Integer> seen=new HashSet<>();
        List<Employee> dupById=employees.stream()
                .filter(e->!seen.add(e.getId()))
                .collect(Collectors.toList());
        duplicate1.forEach(System.out::println);

        //find only duplicate ids--------------------------------------------------------------
        Set<Integer> duplicateIds=employees.stream().collect(Collectors.groupingBy(Employee::getId,Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()>1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());
        System.out.println("duplicate employee by id:"+duplicateIds);










    }
}
