package in.ioi.pw.Service;

import java.sql.Connection;

import in.ioi.pw.DAO.EmployeeDao;
import in.ioi.pw.DAO.EmployeeDaoImpl;
import in.ioi.pw.Model.Employee;

public class EmployeeServiceImpl implements EmployeeService {
	EmployeeDao dao;

	public EmployeeServiceImpl(){
		super();
		dao = new EmployeeDaoImpl();
	}

	public EmployeeServiceImpl(Connection con){
		super();
		dao = new EmployeeDaoImpl(con);
	}
	@Override
	public boolean saveEmployee(Employee emp) {
		// TODO Auto-generated method stub

		return dao.insertEmployee(emp)==1?true:false;
	}

	@Override
	public Employee find(int eid) {
		// TODO Auto-generated method stub

		return dao.selectById(eid);
	}
	@Override
	public boolean delete(int eid) {
		return dao.deleteById(eid)==1?true:false;
	}

	@Override
	public boolean update(Employee emp) {
		return dao.updateEmployee(emp)==1?true:false;
	}

}
