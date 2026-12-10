/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercisiCrudIncidencias.controller;

import exercisiCrudIncidencias.domain.Trabajador;
import exercisiCrudIncidencias.services.TrabajadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Sandy
 */
@Controller
public class trabajadorController {

    @Autowired
    private TrabajadorService trabajadorService;


    @GetMapping("/listaTrabajadores")
    public String mostrarTrabajadores(Model model) {

        trabajadorService.mostrarListaTrabajadores(model);

        return "vistaListaTrabajadores";
    }

    @GetMapping("pagCrearTrabajador")
    public String creacionTrabajador(Model model) {

        return trabajadorService.preparaTrabajadorVacio(model);

    }

    @PostMapping("pagCrearTrabajador")
    public String crearTrabajador(Trabajador trabajador, Model model) {

        return trabajadorService.crearTrabajador(trabajador, model);

    }

    @GetMapping("/prepararBorradoTrabajador/{id}")
    public String prepararBorradoTrabajador(
            @PathVariable Long id,
            Model model) {

        return trabajadorService.prepararBorradoTrabajador(id, model);
    }

    @GetMapping("/borrarTrabajador/{id}")
    public String borrarTrabajador(@PathVariable Long id) {

        return trabajadorService.borrarTrabajador(id);
    }

    @GetMapping("/prepararModificacionTrabajador/{id}")
    public String prepararModificarTrabajador(
            @PathVariable Long id,
            Model model) {

        return trabajadorService.prepararModificarTrabajador(id, model);
    }

    @PostMapping("/modificarTrabajador")
    public String modificarTrabajador(
            Trabajador trabajador) {

        return trabajadorService.modificarTrabajador(trabajador);

    }

    @GetMapping("/estadisticasTrabajador")
    public String mirarEstadisticasTrabajador(Model model) {

        return trabajadorService.mostrarEstadisticasTrabajador(model);
    }

    //Recojo del formulario el id que ha escrito el usuario y se lo mando al service
    @GetMapping("/consultarTrabajadorConcreto")
    public String consultarTrabajador(@RequestParam Long id,Model model){
        
        
        return trabajadorService.buscarTrabajadorConcreto(id, model);
    
}
    
}
