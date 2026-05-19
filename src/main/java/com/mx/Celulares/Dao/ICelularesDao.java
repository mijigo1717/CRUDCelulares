package com.mx.Celulares.Dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Celulares.Dominio.Celulares;

//Esta anotacion indica que esta interfaz es la encargada del acceso a la bd
@Repository
public interface ICelularesDao extends CrudRepository<Celulares, Integer> {

}
