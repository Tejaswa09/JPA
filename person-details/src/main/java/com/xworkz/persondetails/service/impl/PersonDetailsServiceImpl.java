package com.xworkz.persondetails.service.impl;

import com.xworkz.persondetails.entity.PersonEntity;
import com.xworkz.persondetails.repo.PersonDetailsRepo;
import com.xworkz.persondetails.repo.impl.PersonDetailsRepoImpl;
import com.xworkz.persondetails.service.PersonDetailsService;

public class PersonDetailsServiceImpl implements PersonDetailsService {
    PersonDetailsRepo repo;

    public PersonDetailsServiceImpl(){
        repo = new PersonDetailsRepoImpl();
    }
    @Override
    public boolean save(PersonEntity entity) {
        return repo.save(entity);
    }

    @Override
    public boolean updateMobileNumberById(int id, Long mobileNumber) {
      return repo.updateMobileNumberById(id,mobileNumber);
    }

    @Override
    public PersonEntity getDetailsByName(String name) {
        return repo.getDetailsByName(name);
    }
}
