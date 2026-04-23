package com.mycompany.smartcampusapi.resource;

import com.mycompany.smartcampusapi.db.DataStore;
import com.mycompany.smartcampusapi.exception.LinkedResourceNotFoundException;
import com.mycompany.smartcampusapi.model.Room;
import com.mycompany.smartcampusapi.model.Sensor;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

    @GET
    public List<Sensor> getSensors(@QueryParam("type") String type) {
        List<Sensor> allSensors = new ArrayList<>(DataStore.sensors.values());
        if (type != null && !type.isEmpty()) {
            return allSensors.stream()
                    .filter(s -> type.equalsIgnoreCase(s.getType()))
                    .collect(Collectors.toList());
        }
        return allSensors;
    }

    @POST
    public Response createSensor(Sensor sensor) {
        Room room = DataStore.rooms.get(sensor.getRoomId());
        if (room == null) {
            throw new LinkedResourceNotFoundException("Belirtilen roomId bulunamadi.");
        }
        
        DataStore.sensors.put(sensor.getId(), sensor);
        room.getSensorIds().add(sensor.getId()); // Odaya sensörü bağla
        DataStore.readings.put(sensor.getId(), new CopyOnWriteArrayList<>()); 
        
        return Response.status(Response.Status.CREATED).entity(sensor).build();
    }

    // Alt Kaynak (Sub-Resource) Yönlendirmesi
    @Path("/{sensorId}/readings")
    public SensorReadingResource getSensorReadingResource(@PathParam("sensorId") String sensorId) {
        return new SensorReadingResource(sensorId);
    }
}