package com.pro.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.pro.model.User;
import com.pro.util.HibernateUtil;

public class UserDAOImpl implements UserDAO{
	
	
	public void registerUser(User user) {
		 Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(user);

	        tx.commit();
	        session.close();
		
	}
	
	 @Override
	    public User login(String username, String password) {

	        Session session = HibernateUtil
	                .getSessionFactory()
	                .openSession();

	        String hql = "FROM User WHERE username=:u AND password=:p";

	        User user = session.createQuery(hql, User.class)
	                .setParameter("u", username)
	                .setParameter("p", password)
	                .uniqueResult();

	        session.close();

	        return user;
	    }


	

}
