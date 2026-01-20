import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/feedback")
public class FrantPage extends HttpServlet {
    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter p=res.getWriter();
        p.print("<html>");
        p.print("<head>");
           p.print("<title>feedback form</title>");
        p.print("</head>");
        p.print("<body>");
          p.print("<form action='Back' method=post>");
          p.print("enter name :<input type ='text' method=post>");
          p.print("</br></br>");
          p.print("enter the year:<input type='text' method=post>");
          p.print("</br></br>");
          p.print(" Rating:<select Multiple=ratingNumber >");
          p.print("<option >1</option>");
          p.print("<option >2</option>");
          p.print("<option >3</option>");
          p.print("<option >4</option>");
          p.print("<option >5</option>");
          p.print("</select>");
          p.print("</br></br>");
          p.print("<button type='Submit'>submit</button>");
          p.print("</form>");
          p.print("</body>");
          p.print("</html>");



    }
}
