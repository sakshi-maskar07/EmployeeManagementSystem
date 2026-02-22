package com.ems.dao;

import java.util.List;
import com.ems.model.Ems;

public interface EmsDAO {

    void insert(Ems ems);
    List<Ems> getAllEmployees();
    void deleteById(int id);
    void update(Ems ems);
    Ems getById(int id);

}
