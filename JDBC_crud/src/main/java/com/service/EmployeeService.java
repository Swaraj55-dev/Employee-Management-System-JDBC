package com.service;

import com.dao.EmployeeDao;
import com.model.Employee;

public class EmployeeService {

    EmployeeDao dao = new EmployeeDao();

    public void insertEmployee(Employee e) throws Exception {
        dao.insertEmployee(e);
    }
    public void updateEmployee(int id, double salary) throws Exception {
        dao.updateEmployee(id, salary);
    }
    public void deleteEmployee(int id) throws Exception {
        dao.deleteEmployee(id);
    }
    public void fetchAllEmployees() throws Exception {
        dao.fetchAllEmployees();
    }

}
