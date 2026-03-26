package org.atuluttam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;


public class Main
{
    public static void main(String[] args) throws IOException
    {

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
//        Session s1 = sessionFactory.openSession();
//        Transaction t1 = s1.beginTransaction();
//        Employee e1 = new Employee();
//        Employee e2 = new Employee();
//        Employee e3 = new Employee();
//        Address a1 = new Address("PGW", "PNB", "IN");
//        e1.setEmpname("James");
//        e1.setAge(13);
//        e1.setAddress(a1);
//
//        e2.setEmpname("Bond");
//        e2.setAge(14);
//        e2.setAddress(a1);
//
//        e3.setEmpname("James Bond");
//        e3.setAge(15);
//        e3.setAddress(a1);
//        byte image[] = Files.readAllBytes(Paths.get("src/main/resources/emp.jpg"));
//        e1.setImage(image);
//        e2.setImage(image);
//        e3.setImage(image);
//
//        Department d1 = new Department();
//        d1.setDname("SALES");
//        e1.setDept(d1);
//        e2.setDept(d1);
//        e3.setDept(d1);
//
//        s1.persist(d1);
//        s1.persist(e1);
//        s1.persist(e2);
//        s1.persist(e3);
//
//        t1.commit();
//        s1.close();


       Session s2 = sessionFactory.openSession();
       Department d12 = s2.find(Department.class, 1);
      System.out.println(d12);

      List<Employee> employeeList =d12.getEmployeeList();
      for(Employee e: employeeList)
         System.out.println(e);


      Employee e = s2.find(Employee.class, 3);
        System.out.println(e);

        byte imageOfEmp[] = e.getImage();
        Files.write(Paths.get("src/main/resources/empFromDB.jpg"), imageOfEmp);
        s2.close();























        //        System.out.println("Hello world!");
//        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
//        Session s1 = sessionFactory.openSession();
//        Transaction t1 = s1.beginTransaction();
//        Employee e1 = new Employee();
//        Employee e2 = new Employee();
//
//        e1.setEmpname("BCD");
//        e1.setAge(13);
//
//        e2.setEmpname("CDE");
//        e2.setAge(12);
//
//        Address a1 = new Address("ND", "PB", "IN");
//        e1.setAddress(a1);
//        e2.setAddress(a1);
//        byte image[] = Files.readAllBytes(Paths.get("src/main/resources/emp.png"));
//        Department d1 = new Department();
//        d1.setDname("SALES");
//
//        e1.setDept(d1);
//        e1.setImage(image);
//        e2.setDept(d1);
//        e2.setImage(image);
//        s1.persist(d1);
//        s1.persist(e1);
//        s1.persist(e2);
//
//        t1.commit();
//
//        Session s2 = sessionFactory.openSession();
//        Transaction t2 = s2.beginTransaction();
//        Department d4 = s2.find(Department.class, 3);
//        List<Employee> employeeList = d4.getEmployeeList();
//        for(Employee e: employeeList)
//            System.out.println(e);
//        t2.commit();
//        s2.close();

    }
}