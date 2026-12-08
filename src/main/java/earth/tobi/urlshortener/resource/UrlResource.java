package earth.tobi.urlshortener;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

@Path("/url")
public class UrlRessource {
    @POST
    @Path("/create")
    @Produces("text/json")
    public Response createUrl(
            @QueryParam("url") String url,
            @QueryParam("name") String name
    ) {

        return Response.ok(url).build();
    }
}