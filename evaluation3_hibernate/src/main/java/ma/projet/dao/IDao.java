package ma.projet.dao;

import ma.projet.beans.Homme;

import java.util.List;

public interface IDao<T ,ID> {

    boolean create(T o);



    boolean update(T o);
    boolean delete(T o);
    T findById(ID id);


    List<T> findAll();

}
