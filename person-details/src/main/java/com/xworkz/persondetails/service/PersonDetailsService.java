package com.xworkz.persondetails.service;

import com.xworkz.persondetails.entity.PersonEntity;

public interface PersonDetailsService {
    boolean save(PersonEntity entity);

    boolean updateMobileNumberById(int id, Long mobileNumber);

   PersonEntity getDetailsByName(String name);
}
