package topicus5.somtoday;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;


import java.io.IOException;
import topicus5.somtoday.dao.UserDAO;

@WebListener
public class InitializationListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Initializing PokeApp...");
        UserDAO.INSTANCE.findUserByEmail("narekmoradian@gmail.com");
        System.out.println("initialized.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Shutting down PokeApp...");
        System.out.println("PokeApp shutdown.");
    }
}
