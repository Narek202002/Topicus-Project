package topicus5.somtoday.routes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import topicus5.somtoday.dao.ClassDAO;
import topicus5.somtoday.dao.LessonDAO;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.Lesson;
import topicus5.somtoday.service.AuthService;
/**
 * Lesson route.
 */
@Path("/lessons")
public class LessonRoute {

    /**
     * Get a lesson by id.
     * @param id The id of the lesson.
     * @return The lesson.
     */
        @GET
        @Path("/{id}")
        @Produces(MediaType.APPLICATION_JSON)
        public Response getLesson(@PathParam("id") int id) {
            List<Lesson> lessons = LessonDAO.INSTANCE.getLessonsForClass(id);
            if (lessons.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND).entity("No lessons found").build();
            }
            String json = "";
            try {
                json = new ObjectMapper().writeValueAsString(lessons);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return Response.ok(json).build();
        }

        /**
         * Add a lesson.
         * @param headers the headers to get the token
         * @param lesson the lesson
         * @return a response with the added lesson
         */
        @POST
        @Consumes(MediaType.APPLICATION_JSON)
        @Produces(MediaType.APPLICATION_JSON)
        public Response addLesson(@Context HttpHeaders headers, Lesson lesson) {
            AuthService authService = new AuthService();
            String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
            if (token == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
            }
            token = token.substring("Bearer ".length()).trim();
            String role = authService.getRoleFromToken(token);
            if (!role.equals("teacher")) {
                return Response.status(Response.Status.FORBIDDEN)
                        .entity("You are not the teacher of this class").build();
            }
            LessonDAO.INSTANCE.addLesson(lesson);
            String json = "";
            try {
                json = new ObjectMapper().writeValueAsString(lesson);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return Response.ok(json).build();
        }

        /**
         * Delete a lesson.
         * @param headers the headers to get the token
         * @param id the lesson id
         * @return a response if the lesson is deleted
         */
        @DELETE
        @Path("/{id}")
        public Response deleteLesson(@Context HttpHeaders headers, @PathParam("id") int id) {
            AuthService authService = new AuthService();
            String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
            if (token == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
            }
            token = token.substring("Bearer ".length()).trim();
            String role = authService.getRoleFromToken(token);
            if (!role.equals("teacher")) {
                return Response.status(Response.Status.FORBIDDEN)
                        .entity("You are not the teacher of this class").build();
            }
            LessonDAO.INSTANCE.deleteLesson(id);
            return Response.ok().build();
        }

        /**
         * Get all lessons for a student.
         * @param headers the headers to get the token
         * @return a response with the lessons
         */
        @GET
        @Path("/student")
        @Produces(MediaType.APPLICATION_JSON)
        public Response getStudentLessons(@Context HttpHeaders headers) {
            AuthService authService = new AuthService();
            String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
            if (token == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
            }
            token = token.substring("Bearer ".length()).trim();
            String role = authService.getRoleFromToken(token);
            if (!role.equals("student")) {
                return Response.status(Response.Status.FORBIDDEN)
                        .entity("You are not a student").build();
            }
            int studentId = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
            List<Lesson> lessons = LessonDAO.INSTANCE.getLessonsForStudent(studentId);
            if (lessons.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND).entity("No lessons found").build();
            }
            String json = "";
            try {
                json = new ObjectMapper().writeValueAsString(lessons);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return Response.ok(json).build();
        }

        /**
         * Get all lessons for a teacher.
         * @param headers the headers to get the token
         * @return a response with the lessons
         */
        @GET
        @Path("/teacher")
        @Produces(MediaType.APPLICATION_JSON)
        public Response getTeacherLessons(@Context HttpHeaders headers) {
            AuthService authService = new AuthService();
            String token = headers.getHeaderString(HttpHeaders.AUTHORIZATION);
            if (token == null) {
                return Response.status(Response.Status.BAD_REQUEST).entity("Token is missing").build();
            }
            token = token.substring("Bearer ".length()).trim();
            String role = authService.getRoleFromToken(token);
            if (!role.equals("teacher")) {
                return Response.status(Response.Status.FORBIDDEN)
                        .entity("You are not a teacher").build();
            }
            int teacherId = UserDAO.INSTANCE.getId(authService.getEmailFromToken(token));
            List<Lesson> lessons = LessonDAO.INSTANCE.getLessonsForTeacher(teacherId);
            if (lessons.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND).entity("No lessons found").build();
            }
            String json = "";
            try {
                json = new ObjectMapper().writeValueAsString(lessons);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            return Response.ok(json).build();
        }
}
