package org.example.res_voivod_cristina_722;

import org.example.res_voivod_cristina_722.Repository.AstronautRepository;
import org.example.res_voivod_cristina_722.Repository.MissionEventRepository;
import org.example.res_voivod_cristina_722.Repository.SupplyRepository;
import org.example.res_voivod_cristina_722.mODEL.Astronaut;
import org.example.res_voivod_cristina_722.mODEL.MissionEvent;
import org.example.res_voivod_cristina_722.mODEL.Supply;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            List<Astronaut> astronauts = AstronautRepository.load("C:\\Users\\Dell\\Desktop\\Examen Practic MAP\\RES_Voivod_Cristina_722\\src\\main\\java\\org\\example\\res_voivod_cristina_722\\astronauts.json");
            List<MissionEvent> events = MissionEventRepository.load("C:\\Users\\Dell\\Desktop\\Examen Practic MAP\\RES_Voivod_Cristina_722\\src\\main\\java\\org\\example\\res_voivod_cristina_722\\events.json");
            List<Supply> supplies = SupplyRepository.load("C:\\Users\\Dell\\Desktop\\Examen Practic MAP\\RES_Voivod_Cristina_722\\src\\main\\java\\org\\example\\res_voivod_cristina_722\\supplies.json");
            System.out.println("Cerinta 1");
            System.out.println(astronauts.size());
            System.out.println(supplies.size());
            System.out.println(events.size());


            astronauts.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}