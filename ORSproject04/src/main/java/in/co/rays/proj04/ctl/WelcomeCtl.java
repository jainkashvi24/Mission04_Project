package in.co.rays.proj04.ctl;

import in.co.rays.proj04.model.BaseModel;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/WelcomeCtl")
public class WelcomeCtl extends BaseCtl {

	@Override
	public String getView() {
		return ORSView.WELCOME_VIEW;
	}

	@Override
	public BaseModel getModel() {
		return null;
	}

}
