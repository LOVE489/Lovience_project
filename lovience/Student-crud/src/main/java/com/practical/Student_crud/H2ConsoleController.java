package com.practical.Student_crud;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Controller
public class H2ConsoleController {

    private final Servlet h2Servlet;

    public H2ConsoleController() {
        Servlet temp = null;
        try {
            temp = (Servlet) Class.forName("org.h2.server.web.JakartaWebServlet").getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException ignored) {
            try {
                temp = (Servlet) Class.forName("org.h2.server.web.WebServlet").getDeclaredConstructor().newInstance();
            } catch (ReflectiveOperationException ex) {
                throw new IllegalStateException("H2 Console servlet not found on classpath", ex);
            }
        }
        this.h2Servlet = temp;
    }

    @RequestMapping({"/h2-console", "/h2-console/", "/h2-console/*", "/h2-console/**", "/h2-console/login.do", "/h2-console/login.jsp"})
    public void handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        h2Servlet.service(request, response);
    }
}
