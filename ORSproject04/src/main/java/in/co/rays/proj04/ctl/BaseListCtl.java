package in.co.rays.proj04.ctl;

import java.io.IOException;
import java.util.List;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.model.BaseModel;
import in.co.rays.proj04.util.DataUtility;
import in.co.rays.proj04.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public abstract class BaseListCtl<B extends BaseBean, M extends BaseModel> extends BaseCtl<B,M> {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		M model = getModel();
		B bean = populate(request);
		int pageNo = 1;
		int pageSize = 10;

		List<B> list = model.search(bean, pageNo, pageSize);

		ServletUtility.setList(list, request);
		ServletUtility.setPageNo(pageNo, request);
		ServletUtility.setPageSize(pageSize, request);

		ServletUtility.forward(getView(), request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String op = request.getParameter("operation");
		M model = getModel();
		B bean = populate(request);
		int pageNo = DataUtility.getInt(request.getParameter("pageNo"));
		int pageSize = 10;

		if (OP_DELETE.equalsIgnoreCase(op)) {
			String[] ids = request.getParameterValues("ids");
			if (ids != null && ids.length > 0) {
				for (String id : ids) {
					model.delete(DataUtility.getInt(id));
				}

				ServletUtility.setSuccessMessage("record deleted successfully", request);

			} else {
				ServletUtility.setErrorMessage("select at least one record to delete", request);
			}
		}

		if (OP_NEXT.equalsIgnoreCase(op)) {
			pageNo++;
		}

		if (OP_PREVIOUS.equalsIgnoreCase(op)) {
			pageNo--;
		}

		if (OP_SEARCH.equalsIgnoreCase(op)) {
			pageNo = 1;
		}

		List<B> list = model.search(bean, pageNo, pageSize);

		ServletUtility.setList(list, request);
		ServletUtility.setPageNo(pageNo, request);
		ServletUtility.setPageSize(pageSize, request);

		ServletUtility.forward(getView(), request, response);

	}

}
