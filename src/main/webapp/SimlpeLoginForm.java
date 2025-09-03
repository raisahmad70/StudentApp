package src.main.webapp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Scanner;

@WebServlet("/SimlpeLoginForm")
public class SimlpeLoginForm extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out=res.getWriter();
        InputStream inputStream= getServletContext().getResourceAsStream("/LoginForm.html");
        Scanner sc= new Scanner(inputStream);
        String line;
        while ((line=sc.nextLine())!=null)
        {
            out.println(line);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        String name=req.getParameter("name");
        String pwd=req.getParameter("password");
        out.println("<html>");
        out.println("<head>\n" +
                "  <meta charset=\"UTF-8\">\n" +
                "  <title>Welcome Page</title>\n" +
                "  <style>\n" +
                "    body {\n" +
                "      display: flex;\n" +
                "      justify-content: center;\n" +
                "      align-items: center;\n" +
                "      height: 100vh;\n" +
                "      margin: 0;\n" +
                "      background-color: #f0f2f5;\n" +
                "      font-family: Arial, sans-serif;\n" +
                "    }\n" +
                "\n" +
                "    .welcome {\n" +
                "      font-size: 4rem;\n" +
                "      background: linear-gradient(45deg, #ff6f61, #ffeb3b, #4caf50, #2196f3, #9c27b0);\n" +
                "      -webkit-background-clip: text;\n" +
                "      -webkit-text-fill-color: transparent;\n" +
                "      font-weight: bold;\n" +
                "      cursor: pointer;\n" +
                "      text-shadow: 2px 2px 5px rgba(0,0,0,0.2);\n" +
                "      animation: bounce 1.5s infinite;\n" +
                "    }\n" +
                "\n" +
                "    @keyframes bounce {\n" +
                "      0%, 100% { transform: translateY(0); }\n" +
                "      50% { transform: translateY(-10px); }\n" +
                "    }\n" +
                "  </style>\n" +
                "</head>");
        out.println("<body>");
        out.println("<h2>");
        if (name.equalsIgnoreCase("root")&&pwd.equalsIgnoreCase("root"))
        {
          out.println(" <div class=\"welcome\" title=\"Welcom to my page\"> Welcom to my page<br>Keep Smiling </div>");
          out.println("<a href='./'>: Want to fill form Again :</a>");
        }else {
            out.println("<h6>: YOU ARE NOT ENOUGH SMART TO ACCESS THIS PAGE  :</h6>");
            out.println("<a href='./'>: Want to fill form Again :</a>");
        }
        out.println("</h2>");
        out.println("</body>");
        out.println("</html>");

    }
}
