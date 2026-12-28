package in.co.rays.proj04.ctl;

import java.io.IOException;
import java.net.http.HttpRequest;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.exception.DuplicateRecordException;
import in.co.rays.proj04.model.BaseModel;
import in.co.rays.proj04.util.ServletUtility;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//Generic Operation-preload(),validate(),populate(),populateDto()
//Default operation-getView(),getModel()
//Generic work flow-doGet(),doPost(),service()
//Constant buttons & key 
public abstract class BaseCtl<B extends BaseBean, M extends BaseModel> extends HttpServlet {

	public static final String OP_SAVE = "Save";
	public static final String OP_CANCEL = "Cancel";
	public static final String OP_DELETE = "Delete";
	public static final String OP_UPDATE = "Update";
	public static final String OP_SEARCH = "Search";
	public static final String OP_LIST = "List";
	public static final String OP_VIEW = "View";
	public static final String OP_NEXT = "Next";
	public static final String OP_PREVIOUS = "Previous";
	public static final String OP_NEW = "New";
	public static final String OP_GO = "Go";
	public static final String OP_BACK = "Back";
	public static final String OP_LOG_OUT = "Logout";

	public static final String HAS_ERROR = "haserror";
	public static final String MESSAGE = "message";

	public static final String MSG_SUCCESS = "success";
	public static final String MSG_ERROR = "error";

	public void preload() {

	}

	public boolean validate(HttpServletRequest request) {
		boolean pass = true;
		return pass;
	}

	public B populate(HttpServletRequest request) {
		return null;
	}

	public B populateDto(HttpRequest request) {
		return null;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ServletUtility.forward(getView(), request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		M model = getModel();
		B bean = populate(request);

		try {
			if (bean.getId() > 0) {
				model.update(bean);
				request.setAttribute(MSG_SUCCESS, "Record Updated Sucessfully");
			} else {
				model.add(bean);
//				request.setAttribute(MSG_SUCCESS, "Record Saved Successfully");
				ServletUtility.setSuccessMessage("record added successfully", request);
			}
		} catch (DuplicateRecordException e) {
			request.setAttribute(MSG_ERROR, "Record Already exist");

		}

		ServletUtility.forward(getView(), request, response);

	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in service method");
		System.out.println("request method: " + request.getMethod());

		if (request.getMethod().equals("POST") && validate(request) == false) {
			ServletUtility.forward(getView(), request, response);
			return;
		}
		super.service(request, response);
	}

	public abstract String getView();

	public abstract M getModel();

}
