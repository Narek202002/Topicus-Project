package topicus5.somtoday;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;


import java.io.IOException;
import topicus5.somtoday.dao.UserDAO;
/**
 * Initialization listener.
 */
@WebListener
public class InitializationListener implements ServletContextListener {
    /**
     * Initialize the application.
     * @param sce the servlet context event
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Initializing SomToday...");
        System.out.println("initialized.");
    }

    /**
     * Destroy the application.
     * @param sce the servlet context event
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Shutting down SomToday...");
        System.out.println("SomToday shutdown.");
    }
}
