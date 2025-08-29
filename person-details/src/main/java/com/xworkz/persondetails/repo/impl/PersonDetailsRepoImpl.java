package com.xworkz.persondetails.repo.impl;

import com.xworkz.persondetails.entity.PersonEntity;
import com.xworkz.persondetails.repo.GetManager;
import com.xworkz.persondetails.repo.PersonDetailsRepo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class PersonDetailsRepoImpl implements PersonDetailsRepo {
    @Override
    public boolean save(PersonEntity entity) {
        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("xworkz");
        EntityManager manager = managerFactory.createEntityManager();
        manager.getTransaction().begin();
        manager.persist(entity);
        manager.getTransaction().commit();
        return true;
    }

    @Override
    public boolean updateMobileNumberById(int id, Long mobileNumber) {
        EntityManagerFactory managerFactory = Persistence.createEntityManagerFactory("xworkz");
        EntityManager manager = managerFactory.createEntityManager();

        PersonEntity entity = manager.find(PersonEntity.class, id);
        if (entity != null) {
            manager.getTransaction().begin();
            entity.setMobileNumber(mobileNumber);
            manager.merge(entity);
            manager.getTransaction().commit();
        }
        return false;
    }

    @Override
    public PersonEntity getDetailsByName(String name) {
        EntityManager manager = GetManager.getManager();
        Query query=manager.createQuery("select e from PersonEntity e where name= :personName");
        query.setParameter("personName",name);
        return (PersonEntity) query.getSingleResult();
    }
}
