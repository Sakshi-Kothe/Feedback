import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/Back")
public class BackPage extends HttpServlet {
    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter p=res.getWriter();
        String input= req.getParameter("ratingNumber");
        switch(input){
            case "1":
                p.print("100");
                break;
            case "2":
                p.print("100");
                break;
            case "3":
                p.print("100");
                break;
            case "4":
                p.print("500");
                break;
            case "5":
                p.print("1000");

        }
    }
}
