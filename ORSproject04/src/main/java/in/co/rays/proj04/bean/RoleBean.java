package in.co.rays.proj04.bean;

import java.sql.ResultSet;

public class RoleBean extends BaseBean {

	private String name;
	private String description;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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
			this.setDescription(rs.getString("description"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
