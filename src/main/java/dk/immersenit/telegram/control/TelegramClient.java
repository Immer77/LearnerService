package dk.immersenit.telegram.control;

import dk.immersenit.telegram.entity.SendTelegramUpdate;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(baseUri = "https://api.telegram.org")
public interface TelegramClient {


    @GET
    @Path(value = "{key}/getme")
    String getMe(@PathParam("key") String key);

    @POST
    @Path("/{key}/sendMessage")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    void sendMessage(@PathParam("key") String key, SendTelegramUpdate message);


}
