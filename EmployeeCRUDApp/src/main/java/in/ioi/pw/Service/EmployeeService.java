package in.ioi.pw.Service;

import in.ioi.pw.Model.Employee;

public interface EmployeeService {

	boolean saveEmployee(Employee emp);
	Employee find(int eid);
	boolean delete(int eid);
	boolean update(Employee emp);

}
