package com.xworkz.persondetails.repo;

import com.xworkz.persondetails.entity.PersonEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class GetManager {
    public static  EntityManager getManager(){
       EntityManagerFactory managerFactory= Persistence.createEntityManagerFactory("xworkz");
       EntityManager manager=managerFactory.createEntityManager();
       return manager;
    }
}
