package com.example.lab7.service;


import com.example.lab7.model.Bootcamp;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class BootcampService {


    private ArrayList<Bootcamp> bootcamps = new ArrayList<>();

    public ArrayList<Bootcamp> getBootcamps() {
        return bootcamps;
    }

    public void addBootcamp(Bootcamp bootcamp) {
        bootcamps.add(bootcamp);
    }

    public boolean updateBootcamp(String id, Bootcamp newBootcamp) {
        for (int i = 0; i < bootcamps.size(); i++) {
            if (bootcamps.get(i).getId().equals(id)) {
                bootcamps.set(i, newBootcamp);
                return true;
            }
        }
        return false;
    }

    public boolean deleteBootcamp(String id) {
        for (int i = 0; i < bootcamps.size(); i++) {
            if (bootcamps.get(i).getId().equals(id)) {
                bootcamps.remove(i);
                return true;
            }
        }
        return false;
    }



}
