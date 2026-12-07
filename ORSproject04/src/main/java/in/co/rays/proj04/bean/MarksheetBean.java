package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class MarksheetBean extends BaseBean {

	private String rollNo;
	private long studentId;
	private String name;
	private int physics;
	private int chemistry;
	private int maths;

	public String getRollNo() {
		return rollNo;
	}

	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}

	public long getStudentId() {
		return studentId;
	}

	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPhysics() {
		return physics;
	}

	public void setPhysics(int physics) {
		this.physics = physics;
	}

	public int getChemistry() {
		return chemistry;
	}

	public void setChemistry(int chemistry) {
		this.chemistry = chemistry;
	}

	public int getMaths() {
		return maths;
	}

	public void setMaths(int maths) {
		this.maths = maths;
	}

	@Override
	public void setResultset(ResultSet rs) {

		try {
			super.setResultset(rs);
			this.setRollNo(rs.getString("roll_no"));
			this.setStudentId(rs.getLong("student_id"));
			this.setName(rs.getString("name"));
			this.setPhysics(rs.getInt("physics"));
			this.setChemistry(rs.getInt("chemistry"));
			this.setMaths(rs.getInt("maths"));
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
