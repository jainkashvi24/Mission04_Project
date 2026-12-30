package in.co.rays.proj04.ctl;

import in.co.rays.proj04.bean.StudentBean;
import in.co.rays.proj04.model.StudentModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/StudentListCtl")
public class StudentListCtl extends BaseListCtl<StudentBean, StudentModel> {

	@Override
	public String getView() {

		return ORSView.STUDENT_LIST_VIEW;
	}

	@Override
	public StudentModel getModel() {
		return new StudentModel();
	}

}
