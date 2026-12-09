package earth.tobi.urlshortener.resource;

import earth.tobi.urlshortener.database.UrlDAO;
import earth.tobi.urlshortener.model.Url;
import jakarta.servlet.ServletContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.Uri;

import java.io.InputStream;
import java.net.URI;
import java.util.List;

@Path("/")
public class UrlResource {

    // Forward to url when path + url found in db
    @GET
    @Path("{path}")
    public Response getPath(
            @PathParam("path") String path
    ) {
        UrlDAO dao = new UrlDAO();

        try {
            Url urlItem = dao.readById(path);
            System.out.println(urlItem);

            String urlString = urlItem.getUrl();
            System.out.println(path + " >>> " + urlString);

            URI url = URI.create(urlString);
            System.out.println("URL (uri) >>> " + url);

            System.out.println("REDIRECTED >>> " + path + ": " + url);
            return Response.status(Response.Status.MOVED_PERMANENTLY).location(url).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }
    }

    // creates new short url
    @POST
    @Path("url/create")
    @Produces(MediaType.APPLICATION_JSON)
    public Response createUrl(
            @QueryParam("url") String url,
            @QueryParam("name") String name
    ) {
        UrlDAO urlDAO = new UrlDAO();

        System.out.println("URL >>> " + url);
        System.out.println("NAME >>> " + name);

        try {
            Url urlObject = urlDAO.create(new Url(url, name));
            System.out.println("Created new URL Object >>> " + urlObject);
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().build();
        }

        return Response.ok().build();
    }

    @Context
    private ServletContext servletContext;

    // When nothing after "/" - forward to index.html
    @GET
    public Response home() {
        return indexHtml();
    }

    // When index.html after "/" - forward to index.html
    @GET
    @Path("index.html")
    public Response indexHtml() {
        System.out.println("Served file >>> index.html");
        return serveFile("/index.html", MediaType.TEXT_HTML);
    }

    // when index.js after "/" - forward to index.js - for fetch post
    @GET
    @Path("index.js")
    public Response indexJs() {
        System.out.println("Served file >>> index.js");
        return serveFile("/index.js", "text/javascript");
    }

    // stack overflow - shows files (index.html & index.js)
    private Response serveFile(String path, String contentType) {
        InputStream file = servletContext.getResourceAsStream(path);
        System.out.println(file);

        if (file == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(file, contentType).build();
    }
}