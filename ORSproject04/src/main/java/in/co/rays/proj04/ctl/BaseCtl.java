package in.co.rays.proj04.ctl;

import java.io.IOException;

import in.co.rays.proj04.bean.BaseBean;
import in.co.rays.proj04.model.BaseModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public abstract class BaseCtl<B extends BaseBean, M extends BaseModel> extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	}

}
