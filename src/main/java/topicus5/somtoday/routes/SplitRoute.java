package topicus5.somtoday.routes;

import topicus5.somtoday.dao.HomeworkDAO;
import topicus5.somtoday.model.*;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import topicus5.somtoday.service.SplitterService;


@Path("/homework")
public class SplitRoute {

    private SplitterService splitterService;
    private HomeworkDAO dao;

    @POST
    @Path("/{id}/split")
    public Response splitHomework(int id, int parts){
        for(Homework homework: SplitterService.splitHomework(id, parts)){
            dao.addHomework(homework);
        }

        dao.alterHomework(id, dao.findHomeworkByID(id).getTime_indication());


        return Response.ok().build();
    }

}
