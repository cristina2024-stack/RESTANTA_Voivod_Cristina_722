package org.example.res_voivod_cristina_722.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.res_voivod_cristina_722.mODEL.Astronaut;
import org.example.res_voivod_cristina_722.mODEL.MissionEvent;

import java.io.File;
import java.util.List;

public class MissionEventRepository {
    public static List<MissionEvent> load(String filename)throws Exception{
        ObjectMapper obj = new ObjectMapper();
        return List.of(obj.readValue(new File(filename),MissionEvent[].class));
    }
}
