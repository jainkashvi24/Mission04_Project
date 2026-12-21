package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class RoleModel extends BaseModel<RoleBean> {

	@Override
	public long add(RoleBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;
		long pk = nextPk();

		RoleBean existBean = findByName(bean.getName());
		if (existBean != null) {
			throw new DuplicateRecordException("Already Exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);
			PreparedStatement pstmt = conn.prepareStatement("Insert into " + getTable() + " values(?,?,?,?,?,?,?)");
			pstmt.setLong(1, pk);
			pstmt.setString(2, bean.getName());
			pstmt.setString(3, bean.getDescription());
			pstmt.setString(4, bean.getCreatedBy());
			pstmt.setString(5, bean.getModifiedBy());
			pstmt.setTimestamp(6, bean.getCreatedDatetime());
			pstmt.setTimestamp(7, bean.getModifiedDatetime());

			int i = pstmt.executeUpdate();
			System.out.println(i + "Rows affected");
			conn.commit();
			
			pstmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
			throw new ApplicationException("Exception in adding Role");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk;
	}

	@Override
	public void update(RoleBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn = null;

		RoleBean existBean = findByName(bean.getName());
		if (existBean != null && bean.getId() != existBean.getId()) {
			throw new DuplicateRecordException("Already Exists");
		}

		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement(
					"update " + getTable() + " set name=?,description=?,modified_By=?,modified_datetime=? where id=?");// created_By
			pstmt.setString(1, bean.getName());
			pstmt.setString(2, bean.getDescription());
			// pstmt.setString(3, bean.getCreatedBy());
			pstmt.setString(3, bean.getModifiedBy());
			pstmt.setTimestamp(4, bean.getModifiedDatetime());
			pstmt.setLong(5, bean.getId());
			int i = pstmt.executeUpdate();
			System.out.println(i + " Rows affected");
			conn.commit();
			
			pstmt.close();

		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
			throw new ApplicationException("Exception in updating Role");

		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	@Override
	public String getTable() {
		return "st_role";
	}

	@Override
	public RoleBean getBean() {
		return new RoleBean();
	}

	// Business Logic

	public RoleBean findByName(String name) throws ApplicationException {

		RoleBean bean = findByUniqueColumn("name", name);

		return bean;
	}

	@Override
	public String getWhereClause(RoleBean bean) {
		StringBuffer sql = new StringBuffer("");

		if (bean != null) {
			if (bean.getId() > 0) {
				sql.append(" and id= " + bean.getId());
			}
			if (bean.getName() != null && bean.getName().length() > 0) {
				sql.append(" and name like '" + bean.getName() + "%'");
			}
			if (bean.getDescription() != null && bean.getDescription().length() > 0) {
				sql.append(" and description like '" + bean.getDescription() + "%'");
			}
		}

		return sql.toString();
	}

}
