package com.mycompany.smartcampusapi;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import java.net.URI;

@ApplicationPath("/api/v1")
public class SmartCampusAPI extends Application {
    
    // Sunucumuzun çalışacağı adres
    public static final String BASE_URI = "http://localhost:8080/api/v1/";

    // İşte Java'nın aradığı başlama düğmesi (main metodu)
    public static void main(String[] args) {
        try {
            // Yazdığımız tüm rotaları ve hata sınıflarını sunucuya tanıtıyoruz
            final ResourceConfig rc = new ResourceConfig().packages("com.mycompany.smartcampusapi");
            
            // Gömülü sunucuyu başlatıyoruz
            final HttpServer server = GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
            
            System.out.println("---------------------------------------------------");
            System.out.println("🚀 SUNUCU BASARIYLA BASLADI!");
            System.out.println("👉 Test etmek icin tarayicidan su adrese gidin: " + BASE_URI);
            System.out.println("🛑 Durdurmak icin bu konsolda 'Enter' tusuna basin...");
            System.out.println("---------------------------------------------------");
            
            System.in.read(); // Biz Enter'a basana kadar sunucuyu açık tutar
            server.shutdownNow();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}