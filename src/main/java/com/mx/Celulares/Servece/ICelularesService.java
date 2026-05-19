package com.mx.Celulares.Servece;

import java.util.List;

import com.mx.Celulares.Dominio.Celulares;


public interface ICelularesService  {
	
	Celulares guardar(Celulares cel);
	
	Celulares editar (Celulares cel);
	
	Celulares buscat (int id);
	
	void eliminar (int id);
	
	List<Celulares> listar();

}
