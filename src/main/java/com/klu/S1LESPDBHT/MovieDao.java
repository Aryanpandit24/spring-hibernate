package com.klu.S1LESPDBHT;

public interface MovieDao {
	void insert(Movie m);
    void update(Movie m);
    void retrieve(int id );
    void delete(int id);
}
