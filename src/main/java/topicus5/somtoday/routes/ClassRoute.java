package topicus5.somtoday.routes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import java.util.List;
import topicus5.somtoday.dao.ClassDAO;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.Class;
import topicus5.somtoday.model.User;
import topicus5.somtoday.service.AuthService;
/**
 * Class route.
 */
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

    /**
     * Create a class.
     * @param headers the headers to get the token
     * @param c the class
     * @return a response with the created class
     */
    @POST
    @Consumes("application/json")
    @Produces("application/json")
    public Response createClass(@Context HttpHeaders headers, Class c) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int id = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        c.setTeacher_id(id);
        ClassDAO.INSTANCE.createClass(c);
        String json = "";
        try {
            json = new ObjectMapper().writeValueAsString(c);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return Response.ok(json).build();
    }

    /**
     * Delete a class.
     * @param headers the headers to get the token
     * @param id the class id
     * @return a response if the class is deleted
     */
    @DELETE
    @Path("/{id}")
    public Response deleteClass(@Context HttpHeaders headers, @PathParam("id") int id) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int teacher_id = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        if (ClassDAO.INSTANCE.getClassFromId(id).getTeacher_id() != teacher_id) {
            return Response.status(Response.Status.FORBIDDEN).entity("You are not the teacher of this class").build();
        }
        ClassDAO.INSTANCE.deleteClass(id);
        return Response.ok().build();
    }

    /**
     * Add a student to a class.
     * @param headers the headers to get the token
     * @param id the class id
     * @return a response with the added student
     */
    @POST
    @Path("/{id}/students")
    @Consumes("application/json")
    @Produces("application/json")
    public Response addStudentToClass(@Context HttpHeaders headers, @PathParam("id") int id, User user) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int teacher_id = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        if (ClassDAO.INSTANCE.getClassFromId(id).getTeacher_id() != teacher_id) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("You are not the teacher of this class").build();
        }
        try {
            if (UserDAO.INSTANCE.getUserFromName(user.getFirstName(), user.getLastName()) == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Student does not exist").build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Student does not exist").build();
        }
        User student = UserDAO.INSTANCE.getUserFromName(user.getFirstName(), user.getLastName());
        ClassDAO.INSTANCE.addStudentToClass(id, student.getId());
        List<User> newStudentList = ClassDAO.INSTANCE.getStudentsForClass(id);
        String json = "";
        try {
            json = new ObjectMapper().writeValueAsString(newStudentList);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return Response.ok(json).build();
    }

    /**
     * Remove a student from a class.
     * @param headers the headers to get the token
     * @param id the class id
     * @param studentId the student id
     * @return a response with a message if the student is removed
     */
    @DELETE
    @Path("/{id}/students/{studentId}")
    public Response removeStudentFromClass(@Context HttpHeaders headers, @PathParam("id") int id, @PathParam("studentId") int studentId) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int teacher_id = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        if (ClassDAO.INSTANCE.getClassFromId(id).getTeacher_id() != teacher_id) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("You are not the teacher of this class").build();
        }
        ClassDAO.INSTANCE.removeStudentFromClass(id, studentId);
        return Response.ok().build();
    }

}
