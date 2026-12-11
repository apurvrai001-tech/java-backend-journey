package in.ioi.pw.Model;

public class Employee {
	private int eid;
	private String ename;
	private double esal;
	private String eaddr;

	public Employee() {
		super();

	}
	public Employee(int eid,String ename, Double esal, String eaddr) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
		this.eaddr = eaddr;
	}
	public Employee(String ename, Double esal, String eaddr) {
		super();
		this.ename = ename;
		this.esal = esal;
		this.eaddr = eaddr;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public Double getEsal() {
		return esal;
	}
	public void setEsal(Double esal) {
		this.esal = esal;
	}
	public String getEaddr() {
		return eaddr;
	}
	public void setEaddr(String eaddr) {
		this.eaddr = eaddr;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}

}
