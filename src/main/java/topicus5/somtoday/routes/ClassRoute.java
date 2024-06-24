package topicus5.somtoday.routes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import java.util.List;
import topicus5.somtoday.dao.ClassDAO;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.Class;
import topicus5.somtoday.service.AuthService;

@Path("/classes")
public class ClassRoute {

    @GET
    @Produces ("application/json")
    public Response getClasses(@Context HttpHeaders headers) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int id = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        String json = "";
        try {
            json = new ObjectMapper().writeValueAsString(ClassDAO.INSTANCE.getClassesForTeacher(id));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return Response.ok(json).build();
    }
}
