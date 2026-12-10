/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package exercisiCrudIncidencias.services;

import exercisiCrudIncidencias.domain.Trabajador;
import org.springframework.ui.Model;

/**
 *
 * @author Sandy
 */
public interface TrabajadorService {

    void mostrarListaTrabajadores(Model model); //lsita

    String preparaTrabajadorVacio(Model model);

    String crearTrabajador(Trabajador trabajador, Model model);

    String prepararBorradoTrabajador(Long id, Model model);

    String borrarTrabajador(Long id);

    String prepararModificarTrabajador(Long id, Model model);

    String modificarTrabajador(Trabajador trabajador); //un trabajador en concreto

    String mostrarEstadisticasTrabajador(Model model); //model para mandar datos de java al html
    
    String buscarTrabajadorConcreto(Long id,Model model);
}
