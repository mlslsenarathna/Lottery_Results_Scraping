package org.example.model.repository.impl;

import org.example.model.entity.LotteryEntity;
import org.example.model.repository.LotteryRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LotteryRepositoryImpl implements LotteryRepository {
    @Override
    public void registrationResults(LotteryEntity lotteryEntity) {
        Configuration configuration=new Configuration();
        configuration.addAnnotatedClass(org.example.model.entity.LotteryEntity.class);
        configuration.configure("hibernate.cfg.xml");
        SessionFactory factory=configuration.buildSessionFactory();
        Session session=factory.openSession();
        Transaction transaction=session.beginTransaction();
        session.merge(lotteryEntity);
        transaction.commit();
    }
}
