package com.mx.Celulares.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Celulares.Dominio.Celulares;
import com.mx.Celulares.Servece.ICelularesService;


//Le indica a spring que esta clase es un controlador de tipo REST
@RestController
//Define la ruta de acceso ala clase controlladro
@RequestMapping(path = "/api/Celulares")
public class CelularesController {

	@Autowired
	private ICelularesService service;
	
	/* URL: protocolo://host:puerto/Path
	 * 
	 * Path: RequestMapping/endpoint
	 * 
	 * URL: protocolo://host:puerto/RequestMapping/endpoint
	 * 
	 * URL: http://localhost:8001/api/Celulares/listar
	 * 
	 * */
	
	
	//indica que tipo de metodo puede consumirlo y define el endpoint de la funcion
	@GetMapping (value = "listar")
	public List<Celulares>listar(){
		return service.listar();
	}
	
	
	/* Serializacion es el proceso de convertir un  objeto Java a un JSON
	 * Spring hace la serializacion de froma automatica
	 * 
	 * Deserializacioin es el proceso de convertir un JASON a un objeto Java
	 * @requestBody deserializa el cuerpo a la peticion (JSON) a un java
	 * */
	
	//URL: http://localhost:8001/api/Celulares/guardar - POST
	@PostMapping(value = "guardar")
	public Celulares guardar(@RequestBody Celulares cel) {
		return service.guardar(cel);
	}
	
	//URL: http://localhost:8001/api/Celulares/editar - PUT
	@PutMapping(value = "editar")
	public Celulares esditar (@RequestBody Celulares cel) {
		return service.editar(cel);
	}
	
	//URL: http://localhost:8001/api/Celulares/eliminar/1 - DELETE
	@DeleteMapping(value = "eliminar/{id}") 
	//@PathVariable obtien el valor directamente de la url de la peticion
	public void eliminar(@PathVariable int id){
		service.eliminar(id);
	}
	
	@GetMapping (value="buscar/{id}")
	public Celulares buscar(@PathVariable int id) {
		return service.buscat(id);
	}
	
}
