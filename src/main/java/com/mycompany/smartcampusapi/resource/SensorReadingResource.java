package com.mycompany.smartcampusapi.resource;

import com.mycompany.smartcampusapi.db.DataStore;
import com.mycompany.smartcampusapi.exception.LinkedResourceNotFoundException;
import com.mycompany.smartcampusapi.exception.SensorUnavailableException;
import com.mycompany.smartcampusapi.model.Sensor;
import com.mycompany.smartcampusapi.model.SensorReading;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private String sensorId;

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @POST
    public Response addReading(SensorReading reading) {
        // 1. Veritabanından sensörü bul
        Sensor sensor = DataStore.sensors.get(sensorId);

        // 2. Eğer sensör hiç yoksa 404 (veya 422) fırlat
        if (sensor == null) {
            throw new LinkedResourceNotFoundException("Bu ID'ye sahip bir sensör bulunamadı: " + sensorId);
        }

        // 3. İŞTE 100 PUANLIK YER: Sensör bakımda mı kontrolü (403 fırlatır)
        if ("MAINTENANCE".equals(sensor.getStatus().toString())) {
            throw new SensorUnavailableException("Sensör şu an bakımda, veri eklenemez!");
        }

        // 4. Her şey yolundaysa veriyi kaydet
        List<SensorReading> readings = DataStore.readings.get(sensorId);
        if (readings != null) {
            readings.add(reading);
        }

        return Response.status(Response.Status.CREATED).entity(reading).build();
    }

    @GET
    public List<SensorReading> getReadings() {
        return DataStore.readings.get(sensorId);
    }
}