package in.co.rays.proj04.model;

import java.sql.Connection;

import in.co.rays.proj04.bean.FacultyBean;
import in.co.rays.proj04.exception.ApplicationException;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.util.JDBCDataSource;

public class FacultyModel extends BaseModel<FacultyBean> {

	@Override
	public long add(FacultyBean bean) throws ApplicationException, DuplicateRecordException {
		Connection conn=null;
		try {}catch(Exception e) {
			e.printStackTrace();
			JDBCDataSource.trnRollBack(conn);
			throw new ApplicationException("Exception in adding faculty");
		}
		return 0;
	}

	@Override
	public void update(FacultyBean bean) throws ApplicationException, DuplicateRecordException {
		// TODO Auto-generated method stub

	}

	@Override
	public String getTable() {
		// TODO Auto-generated method stub
		return "st_faculty";
	}

	@Override
	public FacultyBean getBean() {
		// TODO Auto-generated method stub
		return new FacultyBean();
	}

	@Override
	public String getWhereClause(FacultyBean bean) {
		StringBuffer sql = new StringBuffer("");
		return sql.toString();
	}

}
