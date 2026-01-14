package chapter09;

public class HttpServletMain {

	public static void main(String[] args) {
		
		hsm(new LoginService());
		hsm(new FileDownloadService());

	}

	public static void hsm(HttpServlet service) {
		service.service();
	}
}
