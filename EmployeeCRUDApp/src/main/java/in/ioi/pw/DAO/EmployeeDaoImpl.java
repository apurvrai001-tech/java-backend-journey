package in.ioi.pw.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.ioi.pw.Model.Employee;
import in.ioi.pw.Util.DBUtil;

public class EmployeeDaoImpl implements EmployeeDao{
	Connection con;
	public EmployeeDaoImpl() {
		super();
		// TODO Auto-generated constructor stub
		con = DBUtil.getConnection();
	}
	public EmployeeDaoImpl(Connection con) {
		super();
		this.con = con;
	}
	private Connection getActiveConnection() throws SQLException {
		if (con == null || con.isClosed()) {
			con = DBUtil.getConnection();
		}
		if (con == null) {
			throw new SQLException("Unable to establish database connection.");
		}
		return con;
	}
	@Override
	public int insertEmployee(Employee emp) {
		try (
				PreparedStatement stat = getActiveConnection().prepareStatement("insert into employee(ename,esal,eaddress) values (?,?,?)")) {
			stat.setString(1, emp.getEname());
			stat.setDouble(2, emp.getEsal());
			stat.setString(3, emp.getEaddr());
			return stat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}


	@Override
	public Employee selectById(int eid) {
		try (PreparedStatement stat = getActiveConnection().prepareStatement("select * from employee where eid = ?")) {
			stat.setInt(1, eid);
			try (ResultSet rs = stat.executeQuery()) {
				if (rs.next()) {
					return new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getString(4));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int deleteById(int eid) {
		try (PreparedStatement stat = getActiveConnection().prepareStatement("delete from employee where eid = ?")) {
			stat.setInt(1, eid);
			return stat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public int updateEmployee(Employee emp) {
		try (PreparedStatement stat = getActiveConnection()
				.prepareStatement("update employee set ename = ?, esal = ?, eaddress = ? where eid = ?")) {
			stat.setString(1, emp.getEname());
			stat.setDouble(2, emp.getEsal());
			stat.setString(3, emp.getEaddr());
			stat.setInt(4, emp.getEid());
			return stat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

}
