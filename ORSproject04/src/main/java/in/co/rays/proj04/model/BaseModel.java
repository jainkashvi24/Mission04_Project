package in.co.rays.proj04.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DatabaseException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public abstract class BaseModel<T extends BaseBean> {

	public abstract long add(T bean) throws ApplicationException, DuplicateRecordException;

	public abstract void update(T bean) throws ApplicationException, DuplicateRecordException;

	public abstract String getTable();

	public abstract T getBean();

	public abstract String getWhereClause(T bean);

	public Integer nextPk() throws DatabaseException {
		Connection conn = null;
		int pk = 0;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select max(id) from " + getTable());
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				pk = rs.getInt(1);
				System.out.println("max id is : " + pk);
			}
			rs.close();

		} catch (Exception e) {
			e.printStackTrace();
			 throw new DatabaseException("Exception getting pk");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return pk + 1;
	}

	public T findByUniqueColumn(String column, String value) {
		T bean = null;
		Connection conn = null;
		StringBuffer sql = new StringBuffer("Select * from " + getTable() + " where " + column + " = '" + value + "'");

		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql.toString());
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = getBean();
				bean.setResultset(rs);
			}
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("Exception : Excption in getting by column");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean;
	}

	public void delete(int id) {
		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("Delete from " + getTable() + " where id=?");
			pstmt.setLong(1, id);

			int i = pstmt.executeUpdate();

			System.out.println(i + " Rows affected");

			conn.commit();

			System.out.println("Recored Deleted Successfully");
		} catch (Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
	}

	public T findByPk(long pk) throws ApplicationException {
		T bean = null;

		Connection conn = null;
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select * from " + getTable() + " where id=?");
			pstmt.setLong(1, pk);

			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = getBean();
				bean.setResultset(rs);
			}
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("Exception in getting by pk");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return bean;
	}

	public List<T> search(T bean, int pageNo, int pageSize) throws ApplicationException {
		bean = null;
		Connection conn = null;
		ArrayList<T> list = new ArrayList<T>();
		StringBuffer sql = new StringBuffer("Select * from " + getTable() + " where 1=1");

		sql.append(this.getWhereClause(bean));

		if (pageSize > 0) {
			pageNo = (pageNo - 1) * pageSize;// index formula
			sql.append(" limit " + pageNo + "," + pageSize);
		}
		System.out.println("sql========>" + sql.toString());
		try {
			conn = JDBCDataSource.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql.toString());
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = getBean();
				bean.setResultset(rs);
				list.add(bean);
			}

			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}

		return list;
	}

	// Search with pagination
	public List<T> list(int pageNo, int pageSize) throws ApplicationException {

		ArrayList<T> list = new ArrayList<T>();
		Connection conn = null;
		T bean = null;

		StringBuffer sql = new StringBuffer("Select * from " + getTable());

		if (pageSize > 0) {
			pageNo = (pageNo - 1) * pageSize;
			sql.append(" limit " + pageNo + "," + pageSize);
		}
		System.out.println("SQL =======>" + sql.toString());

		try {
			conn = JDBCDataSource.getConnection();

			PreparedStatement pstmt = conn.prepareStatement(sql.toString());
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				bean = getBean();
				bean.setResultset(rs);
				list.add(bean);
			}
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new ApplicationException("Exception:Exception in getting list");
		} finally {
			JDBCDataSource.closeConnection(conn);
		}
		return list;
	}

	public List<T> list() throws ApplicationException {
		return list(0, 0);
	}

}
