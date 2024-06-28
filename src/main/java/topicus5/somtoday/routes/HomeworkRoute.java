package topicus5.somtoday.routes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import topicus5.somtoday.dao.HomeworkDAO;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.*;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import topicus5.somtoday.service.AuthService;

/**
 * Homework route.
 */
@Path("/homework")
public class HomeworkRoute {

    /**
     * Get the homework for a student.
     * @param headers the headers to get the token
     * @return a response with the homework for the student
     */
    @GET
    @Produces("application/json")
    public Response getHomework(@Context HttpHeaders headers) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int studentId = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        ArrayList<Homework> homeworkList = HomeworkDAO.INSTANCE.getHomeworkForStudent(studentId);

        String json = "";
        try {
            json = new ObjectMapper().writeValueAsString(homeworkList);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return Response.ok(json).build();
    }

    /**
     * Complete a homework.
     * @param studentHomeworkId the id of the student homework
     * @param headers the headers to get the token
     * @return a response with the completed homework
     */
    @PUT
    @Path("/{id}")
    public Response completeHomework(@PathParam("id") int studentHomeworkId, @Context HttpHeaders headers) {
        AuthService authService = new AuthService();
        String token =
                headers.getHeaderString(HttpHeaders.AUTHORIZATION).substring("Bearer ".length())
                        .trim();
        int studentId = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        HomeworkDAO.INSTANCE.updateHomeworkStatus(studentHomeworkId, "done");
        return Response.ok().build();
    }

    /**
     * Add a homework to the calendar.
     * @param headers the headers to get the token
     * @param homework the homework
     * @return a response with the added homework
     */
    @PUT
    @Path("/calendar")
    public Response addToCalendar(@Context HttpHeaders headers, Homework homework)
            throws SQLException {
        AuthService authService = new AuthService();
        String token =
                headers.getHeaderString(HttpHeaders.AUTHORIZATION).substring("Bearer ".length())
                        .trim();
        int studentId = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        HomeworkDAO.INSTANCE.addToCalendar(homework, studentId);
        return Response.ok().build();
    }

    @DELETE
    @Path("/calendar/{id}")
    public Response removeFromCalendar(@PathParam("id") int studentHomeworkId, @Context HttpHeaders headers) {
        HomeworkDAO.INSTANCE.removeFromCalendar(studentHomeworkId);
        return Response.ok().build();
    }

    @GET
    @Path("/calendar")
    @Produces("application/json")
    public Response getHomeworkAddedToCalendar(@Context HttpHeaders headers) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        int studentId = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
        List<Homework> homeworkList = HomeworkDAO.INSTANCE.getHomeworkAddedToCalendar(studentId);
        String json = "";
        try {
            json = new ObjectMapper().writeValueAsString(homeworkList);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return Response.ok(json).build();
    }

    @POST
    @Path("/add")
    @Consumes("application/json")
    @Produces("application/json")
    public Response addHomework(@Context HttpHeaders headers, Homework homework) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        if (!Objects.equals(authService.getRoleFromToken(token), "teacher")) {
            return Response.status(Response.Status.FORBIDDEN).entity("You are not allowed to add homework").build();
        }

        HomeworkDAO.INSTANCE.addHomework(homework);
        return Response.ok().build();
    }

    @GET
    @Path("/{classId}")
    @Produces("application/json")
    public Response getHomeworkForClass(@PathParam("classId") int classId) {
        List<Homework> homeworkList = HomeworkDAO.INSTANCE.getHomeworkForClass(classId);
        String json = "";
        try {
            json = new ObjectMapper().writeValueAsString(homeworkList);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        if (homeworkList.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).entity("No homework found for this class").build();
        }
        return Response.ok(json).build();
    }

    @POST
    @Path("/split")
    @Consumes("application/json")
    @Produces("application/json")
    public Response splitHomework(@Context HttpHeaders headers, Homework homework) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        homework.setTime_indication(HomeworkDAO.INSTANCE.findHomeworkByID(homework.getId()).getTime_indication());
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        HomeworkDAO.INSTANCE.splitHomework(homework, UserDAO.INSTANCE.getId(authService.getEmailFromToken(token)));
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteHomework(@PathParam("id") int id, @Context HttpHeaders headers) {
        AuthService authService = new AuthService();
        String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
        }
        token = token.substring("Bearer ".length()).trim();
        if (!Objects.equals(authService.getRoleFromToken(token), "teacher")) {
            return Response.status(Response.Status.FORBIDDEN).entity("You are not allowed to delete homework").build();
        }
        HomeworkDAO.INSTANCE.deleteHomework(id);
        return Response.ok().build();
    }
}
