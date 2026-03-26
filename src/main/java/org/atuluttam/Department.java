package org.atuluttam;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int did;
    String dname;
   @OneToMany(mappedBy = "dept", cascade = CascadeType.ALL)
   @OrderBy("empname ASC")
   List<Employee> employeeList;

    public int getDid() {
        return did;
    }

    public void setDid(int did) {
        this.did = did;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public Department(String dname, List<Employee> employeeList) {
        this.dname = dname;
        this.employeeList = employeeList;
    }

        public Department() {
        }

    @Override
    public String toString() {
        return "Department{" +
                "did=" + did +
                ", dname='" + dname + '\'' +
                '}';
    }
}
