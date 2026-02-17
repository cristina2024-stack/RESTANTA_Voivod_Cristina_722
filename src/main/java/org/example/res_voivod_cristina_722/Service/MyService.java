package org.example.res_voivod_cristina_722.Service;

import org.example.res_voivod_cristina_722.mODEL.Astronaut;
import org.example.res_voivod_cristina_722.mODEL.AstronautStatus;
import org.example.res_voivod_cristina_722.mODEL.MissionEvent;

import java.io.PrintWriter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MyService {
    public List<Astronaut>filterBySpaceCraft(List<Astronaut> astronauts, String spacecraft){
        return astronauts.stream().filter(a->a.getSpacecraft().equals(spacecraft) && a.getStatus().equals(AstronautStatus.ACTIVE)).collect(Collectors.toList());
    }
    public List<Astronaut>sortByExperience(List<Astronaut> astronauts){
        return astronauts.stream().sorted(Comparator.comparing(Astronaut::getExperienceLevel).reversed().thenComparing(Astronaut::getName)).collect(Collectors.toList());
    }
    public void saveToFile(List<Astronaut> astronauts){
        try(PrintWriter out = new PrintWriter("astronauts_sorted.txt")){
            for(int i = astronauts.size()-1; i >= 0; i--){
                out.println(astronauts.get(i));
            }
        }
        catch(Exception e){e.printStackTrace();}
    }
    public int calculateRiskScore(MissionEvent event){
        return switch(event.getType()){
            case EVA->event.getBasePoints() + 2 * event.getDay();
            case SCIENCE->event.getBasePoints() +  event.getDay() % 4;
            case MEDICAL -> event.getBasePoints() - 2 * event.getDay() % 3;
            case COMMUNICATION-> event.getBasePoints() + 5;
            case SYSTEM_FAILURE -> event.getBasePoints() - event.getDay() - 3;
        };

    }
}
