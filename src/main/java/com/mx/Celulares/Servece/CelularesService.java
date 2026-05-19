package com.mx.Celulares.Servece;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Celulares.Dao.ICelularesDao;
import com.mx.Celulares.Dominio.Celulares;


//Indica que la clase contiene toda la logica del negocio de API
@Service
public class CelularesService implements ICelularesService{
	
	//Inyectamos el repositorio en el servicio
	@Autowired
	private ICelularesDao dao;

	@Override
	public Celulares guardar(Celulares cel) {
		return dao.save(cel);
	}

	@Override
	public Celulares editar(Celulares cel) {
		return dao.save(cel);
	}

	@Override
	public Celulares buscat(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
		
	}

	@Override
	public List<Celulares> listar() {
		return (List<Celulares>) dao.findAll();
	}

}
