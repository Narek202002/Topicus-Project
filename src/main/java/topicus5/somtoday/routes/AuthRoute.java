package topicus5.somtoday.routes;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import topicus5.somtoday.model.User;
import topicus5.somtoday.service.AuthService;
/**
 * Authentication route.
 */
@Path("/auth")
public class AuthRoute {
    private final AuthService authService = new AuthService();

    /**
     * Login a user.
     * @param user the user
     * @return a response with a token if the user is authenticated
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/login")
    public Response login(User user) {
        try {
            if (user == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("User data is missing")
                        .build();
            }
            if (authService.authenticate(user.getEmail(), user.getPassword(), user.getRole())) {
                String token = authService.generateToken(user.getEmail(), user.getRole());
                return Response.ok().entity("{\"token\": \"" + token + "\"}").build();
            } else {
                return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials")
                        .build();
            }
        } catch (SQLException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(e.getMessage())
                    .build();
        }
    }
    /**
     * Test endpoint.
     * @return a response with a message that the server is running
     */
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public Response testEndpoint() {
        return Response.ok("Server is running and can handle requests.").build();
    }
    /**
     * Verify a token.
     * @param headers the headers to get the token
     * @return a response with the email and role of the user
     */
    @GET
    @Path("/verify")
    public Response verifyToken(@Context HttpHeaders headers) {
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        String role = authService.getRoleFromToken(token);
        String email = authService.getEmailFromToken(token);
        if (role == null) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid token").build();
        }
        return Response.ok().entity("{\"email\": \"" + email + "\",\"role\": \"" + role + "\"}")
                .build();
    }
    /**
     * Register a user.
     * @param headers the headers to get the token
     * @param user the user to register
     * @return a response with a message if the user is registered
     */
    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response registerUser(@Context HttpHeaders headers, User user) {
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        String role = authService.getRoleFromToken(token);
        if (role == null || !role.equals("admin")) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("Unauthorized access")
                    .build();
        }
        if (user == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("User data is missing")
                    .build();
        }
        if (authService.registerUser(user.getFirstName(), user.getLastName(), user.getEmail(),
                                     user.getPassword(), user.getRole())) {
            return Response.ok().entity("{\"message\": \"User registered successfully\"}").build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST).entity("User already exists")
                    .build();
        }
    }

}
