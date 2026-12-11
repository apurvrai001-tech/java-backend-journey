package in.ioi.pw.DAO;

import in.ioi.pw.Model.Employee;

public interface EmployeeDao {
	int insertEmployee(Employee emp);

	Employee selectById(int eid);

	int deleteById(int eid);

	int updateEmployee(Employee emp);

}
