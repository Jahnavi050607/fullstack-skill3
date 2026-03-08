
package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class HQLApp {

public static void main(String[] args){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

session.save(new Product("Laptop","Electronics",65000,10));
session.save(new Product("Phone","Electronics",30000,15));
session.save(new Product("Mouse","Accessories",500,50));
session.save(new Product("Keyboard","Accessories",1200,30));
session.save(new Product("Monitor","Electronics",15000,8));
session.save(new Product("Printer","Electronics",9000,5));

tx.commit();

List<Product> asc = session.createQuery(
"FROM Product ORDER BY price ASC", Product.class).list();

System.out.println("Ascending price:");
asc.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

Query<Product> q = session.createQuery("FROM Product",Product.class);
q.setFirstResult(0);
q.setMaxResults(3);

List<Product> first3=q.list();
System.out.println("First 3 products:");
first3.forEach(p->System.out.println(p.getName()));

Long total = session.createQuery(
"SELECT COUNT(*) FROM Product",Long.class).uniqueResult();

System.out.println("Total Products: "+total);

session.close();
}
}
