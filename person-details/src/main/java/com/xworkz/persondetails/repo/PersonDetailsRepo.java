package com.xworkz.persondetails.repo;

import com.xworkz.persondetails.entity.PersonEntity;

public interface PersonDetailsRepo {
    boolean save(PersonEntity entity);

    boolean updateMobileNumberById(int id, Long mobileNumber);

    PersonEntity getDetailsByName(String name);
}
