package topicus5.somtoday.routes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import topicus5.somtoday.dao.LessonDAO;
import topicus5.somtoday.model.Lesson;

@Path("/lessons")
public class LessonRoute {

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
}
