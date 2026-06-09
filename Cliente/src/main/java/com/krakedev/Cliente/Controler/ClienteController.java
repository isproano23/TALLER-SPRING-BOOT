package com.krakedev.Cliente.Controler;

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

import com.krakedev.Cliente.entidades.Cliente;
import com.krakedev.Cliente.services.ServicioCliente;

@RestController

@RequestMapping("/clientes")
 public class ClienteController {
	
	//private final ServicioCliente serviciocliente = new ServicioCliente();
	
	@Autowired
    private ServicioCliente serviciocliente; 

	
	@PostMapping
	public Cliente crear(@RequestBody Cliente cliente) {
		return serviciocliente.crear(cliente);
		
	}
	
   @GetMapping
   public  List<Cliente> listar(){
	   return serviciocliente.listar();
   }
   
   
   @GetMapping("/{cedula}")
   public  Cliente busCliente(@PathVariable String cedula) {
	   
	   return serviciocliente.buscarPorCedula(cedula);
   }
   
   
   @PutMapping("/{cedula}")
   public Cliente actualizar(@PathVariable String cedula , @RequestBody Cliente clienteactualizado) {
	   
	   return serviciocliente.Actualizar(cedula, clienteactualizado);
	   
   }
   
   @DeleteMapping("/{cedula}")
   public boolean eliminar(@PathVariable String cedula) {
	   return serviciocliente.eliminar(cedula);
   }
}
