package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

public static void main(String[] args){

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session session = sf.openSession();

session.beginTransaction();

Project p = new Project(
"Library System",
"Online Library Project",
new Date(),
"Active"
);

session.save(p);

session.getTransaction().commit();

System.out.println("Project Inserted Successfully");

Project project = session.get(Project.class,1);

if(project!=null)
{
System.out.println("Project Name: "+project.getName());
System.out.println("Status: "+project.getStatus());
}

session.close();
sf.close();
}
}