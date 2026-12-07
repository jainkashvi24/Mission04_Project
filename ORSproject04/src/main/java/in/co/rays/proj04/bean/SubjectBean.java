package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class SubjectBean extends BaseBean {

	private String name;
	private long courseId;
	private String courseName;
	private String description;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getCourseId() {
		return courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public void setResultset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setName(rs.getString("name"));
			this.setCourseId(rs.getLong("course_Id"));
			this.setCourseName(rs.getString("course_name"));
			this.setDescription(rs.getString("description"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
