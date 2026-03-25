package com.klu.S1LESPDBHT;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ac = new ClassPathXmlApplicationContext("beans.xml");
	     
	     MovieDao mao = (MovieDao) ac.getBean("dao");
	       //           insert 
	         Movie  m1 =new Movie(1, "Monsters" , "Family" , 8.00);
	         mao.insert(m1);
	         Movie  m2 =new Movie(2, "All about Eve" , "Drama" , 7.08);
	         mao.insert(m2);
	         
	         
	         // retrieve
	         mao.retrieve(1);
	          mao.retrieve(2);
	          
	          
	         //   update
	         
	         Movie m3 = new Movie(1, "Doreamon" , "Family" , 9.99);
	       
	         mao.update(m3);
	         
	      // delete 
	         mao.delete(2);
	}

}
