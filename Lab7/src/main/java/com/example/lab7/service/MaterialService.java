package com.example.lab7.service;

import com.example.lab7.model.Material;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
@Service
public class MaterialService {

    private ArrayList<Material> materials = new ArrayList<>();

    public ArrayList<Material> getMaterials() {
        return materials;
    }

    public void addMaterial(Material material) {
        materials.add(material);
    }

    public boolean updateMaterial(String id, Material newMaterial) {
        for (int i = 0; i < materials.size(); i++) {
            if (materials.get(i).getId().equals(id)) {
                materials.set(i, newMaterial);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMaterial(String id) {
        for (int i = 0; i < materials.size(); i++) {
            if (materials.get(i).getId().equals(id)) {
                materials.remove(i);
                return true;
            }
        }
        return false;
    }


}
