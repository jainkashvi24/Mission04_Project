package in.co.rays.proj04.bean;

import java.sql.ResultSet;
import java.util.Date;

public class TimeTableBean extends BaseBean {

	private String semester;
	private String description;
	private Date examDate;
	private String examTime;
	private long courseId;
	private String courseName;
	private long subjectId;
	private String subjectName;

	public String getSemester() {
		return semester;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getExamDate() {
		return examDate;
	}

	public void setExamDate(Date examDate) {
		this.examDate = examDate;
	}

	public String getExamTime() {
		return examTime;
	}

	public void setExamTime(String examTime) {
		this.examTime = examTime;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public long getCourseId() {
		return courseId;
	}

	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}

	public long getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(long subjectId) {
		this.subjectId = subjectId;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	@Override
	public void setResultset(ResultSet rs) {
		try {
			super.setResultset(rs);
			this.setSemester(rs.getString("semester"));
			this.setDescription(rs.getString("description"));
			this.setExamDate(rs.getDate("exam_date"));
			this.setExamTime(rs.getString("exam_time"));
			this.setCourseId(rs.getLong("course_id"));
			this.setCourseName(rs.getString("course_name"));
			this.setSubjectId(rs.getLong("subject_id"));
			this.setSubjectName(rs.getString("subject_name"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
