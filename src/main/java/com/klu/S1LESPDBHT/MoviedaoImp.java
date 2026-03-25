package com.klu.S1LESPDBHT;

import org.springframework.orm.hibernate5.HibernateTemplate;

public class MoviedaoImp implements MovieDao {
   
	HibernateTemplate ht;
    public void setht(HibernateTemplate ht) {
       this.ht=ht;
     }
    @Override
public void insert(Movie m) {
 // TODO Auto-generated method stub
      ht.save(m);
      System.out.println("Inserted successfully ...");
 
}
    @Override
public void update(Movie m) {
 // TODO Auto-generated method stub
       ht.update(m);
       System.out.println("Updated successfully ...");
}
@Override
public void retrieve(int id) {
 // TODO Auto-generated method stub
   Movie m = (Movie )ht.get(Movie.class, id);
     if(m!=null) {
       System.out.println(m.getId() +" "+ m.getTitle() +" " + m.getGenre() +" " + m.getRating());
       
     }
 
}

@Override
public void delete(int id) {
 // TODO Auto-generated method stub
 Movie m = (Movie)ht.get(Movie.class, id);
 if(m!=null) {
 ht.delete(m);
 System.out.println("Deleted successfully ...");
 }
}
}
