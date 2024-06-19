package topicus5.somtoday.routes;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import topicus5.somtoday.model.User;
import topicus5.somtoday.service.AuthService;

@Path("/auth")
public class AuthRoute {
    private AuthService authService = new AuthService();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/login")
    public Response login(User user) {
        try {
            if (user == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("User data is missing").build();
            }
            if (authService.authenticate(user.getEmail(), user.getPassword())) {
                String token = authService.generateToken(user.getEmail());
                return Response.ok().entity("{\"token\": \"" + token + "\"}").build();
            } else {
                return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials").build();
            }
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage()).build();
        }
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response testEndpoint() {
        return Response.ok("Server is running and can handle requests.").build();
    }
}
