package com.krakedev.Cliente.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.krakedev.Cliente.entidades.Cliente;



@Service
public class ServicioCliente {

	private ArrayList<Cliente> clientes = new ArrayList<Cliente>();
	
	
	public Cliente buscarPorCedula(String cedula) {
		
		for (Cliente c: clientes) {
			
			if(c.getCedula().equals(cedula)) {
				return c;
				
			}
			
		}
		
		return null;
		
	}
	
	
	public Cliente crear(Cliente cliente) {
		
		Cliente existente=buscarPorCedula(cliente.getCedula());
		
		if(existente!=null) {
			return null;
		}else {
			clientes.add(cliente);
			
			
			System.out.println(cliente);
			
			System.out.println(" Cédula: " + cliente.getCedula());
			
			return cliente;
		
		}
		
		
	}
	
	public List<Cliente> listar() {
		return clientes;

	}

	public Cliente Actualizar(String cedula, Cliente clienteActualizado) {

		Cliente cliente = buscarPorCedula(cedula);

		if (cliente != null) {
			cliente.setNombre(clienteActualizado.getNombre());
			cliente.setApellido(clienteActualizado.getApellido());
			cliente.setEmail(clienteActualizado.getEmail());
		}

		return cliente;

	}
	
	
	public boolean eliminar(String cedula) {
		
		Cliente cliente  =buscarPorCedula(cedula);
		
		if(cliente!= null) {
			clientes.remove(cliente);
			return true;
		}else {
			return false; 
		}
		
	}

}
