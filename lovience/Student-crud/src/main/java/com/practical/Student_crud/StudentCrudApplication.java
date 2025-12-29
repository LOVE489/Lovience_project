package com.practical.Student_crud;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import jakarta.servlet.Servlet;

@SpringBootApplication
public class StudentCrudApplication {

    public static void main(String[] args) {
        
        SpringApplication.run(StudentCrudApplication.class, args);
    }

    private static final Logger log = LoggerFactory.getLogger(StudentCrudApplication.class);

    @Bean
    public CommandLineRunner showH2ConsoleUrl(Environment env) {
        return args -> {
            String port = env.getProperty("server.port", "8080");
            String path = env.getProperty("spring.h2.console.path", "/h2-console");
            log.info("H2 console available at http://localhost:{}{}", port, path);
        };
    }

    @Bean
    public ServletRegistrationBean<Servlet> h2ConsoleServletRegistration() {
        try {
            // Prefer Jakarta servlet if available (Tomcat 11 / Servlet 6)
            Servlet servlet = (Servlet) Class.forName("org.h2.server.web.JakartaWebServlet").getDeclaredConstructor().newInstance();
            ServletRegistrationBean<Servlet> reg = new ServletRegistrationBean<>(servlet, "/h2-console/*", "/h2-console");
            reg.setName("H2Console");
            return reg;
        } catch (ReflectiveOperationException ignored) {
        }
        try {
            Servlet servlet = (Servlet) Class.forName("org.h2.server.web.WebServlet").getDeclaredConstructor().newInstance();
            ServletRegistrationBean<Servlet> reg = new ServletRegistrationBean<>(servlet, "/h2-console/*", "/h2-console");
            reg.setName("H2Console");
            return reg;
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("H2 Console servlet class not found on classpath", ex);
        }
    }

    @Bean
    public ServletRegistrationBean<Servlet> pingServlet() {
        jakarta.servlet.http.HttpServlet servlet = new jakarta.servlet.http.HttpServlet() {
            @Override
            protected void doGet(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp) throws java.io.IOException {
                resp.setContentType("text/plain");
                resp.getWriter().print("pong");
            }
        };
        ServletRegistrationBean<Servlet> reg = new ServletRegistrationBean<>(servlet, "/ping");
        reg.setName("PingServlet");
        return reg;
    }
}