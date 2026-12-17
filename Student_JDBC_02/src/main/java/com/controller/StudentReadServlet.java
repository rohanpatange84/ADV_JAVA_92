
package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOFactory;
import com.model.Student;

@WebServlet("/read")
public class StudentReadServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public StudentReadServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        StudentDAO dao = StudentDAOFactory.getStudentDAO();
        List<Student> list = dao.readStudent();
        Student s1 = new Student();

        out.print(
            "<!DOCTYPE html>\r\n"
            + "<html>\r\n"
            + "<head>\r\n"
            + "    <title>Student Table</title>\r\n"
            + "\r\n"
            + "    <style>\r\n"
            + "        table {\r\n"
            + "            width: 50%;\r\n"
            + "            margin: auto;\r\n"
            + "            border-collapse: collapse;\r\n"
            + "            text-align: center;\r\n"
            + "        }\r\n"
            + "\r\n"
            + "        th, td {\r\n"
            + "            border: 1px solid black;\r\n"
            + "            padding: 10px;\r\n"
            + "        }\r\n"
            + "\r\n"
            + "        th {\r\n"
            + "            background-color: lightblue;\r\n"
            + "            color: black;\r\n"
            + "        }\r\n"
            + "\r\n"
            + "        td {\r\n"
            + "            background-color: lightyellow;\r\n"
            + "        }\r\n"
            + "\r\n"
            + "        h2 {\r\n"
            + "            color: green;\r\n"
            + "            text-align: center;\r\n"
            + "        }\r\n"
            + "    </style>\r\n"
            + "\r\n"
            + "</head>\r\n"
            + "<body>\r\n"
            + "\r\n"
            + "    <h2>Student Details</h2>\r\n"
            + "\r\n"
            + "    <table>\r\n"
            + "        <tr>\r\n"
            + "            <th>ID</th>\r\n"
            + "            <th>Name</th>\r\n"
            + "            <th>Marks</th>\r\n"
            + "        </tr>\r\n"
        );

        for (int i = 0; i < list.size(); i++) {

            s1 = list.get(i);

            String str = String.format("%-5d %-10s %-5f", s1.getId(), s1.getName(), s1.getMark());

            out.print("<tr>\r\n"
                + "            <td>" + s1.getId() + "</td>\r\n"
                + "            <td>" + s1.getName() + "</td>\r\n"
                + "            <td>" + s1.getMark() + "</td>\r\n"
                + "        </tr>\r\n"
            );
        }

        out.print(
            "    </table>\r\n"
            + "\r\n"
            + "</body>\r\n"
            + "</html>\r\n"
        );
    }
}
