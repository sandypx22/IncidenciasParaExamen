/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercisiCrudIncidencias.controller;

import exercisiCrudIncidencias.domain.Incidencia;
import exercisiCrudIncidencias.services.IncidenciaService;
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
public class incidenciasController {
    
    @Autowired
    private IncidenciaService incidenciaService;
    
    @GetMapping("/loginIncidencias")
    public String paginaLogin() {
        
        return "vistaLogin";
        
    }
    
    @PostMapping("/loginIncidencias") //
    public String verificarLogin(
            @RequestParam("user") String user,
            @RequestParam("passw") String passw,
            Model model) { //uso model para mandar desde el controler al html el error

        return incidenciaService.comprobarLogin(user, passw, model);   //retorno el metodo q decidira la vista
    }

    //rutap para ver la pag principal
    @GetMapping("/paginaInicio")
    public String paginaIncio(Model model) { //creo una incidencia vacia para cuando abran el formulario 
        return "vistaInicio";
    }
    
    @GetMapping("/pagAñadir")
    public String paginaAñadir(Model model) {
        return incidenciaService.preparaInciVacia(model); //aqui en este metodo doy vista al formulario vacio 
    }
    
    @PostMapping("/pagAñadir")
    public String pagAddRecoger(Incidencia incidencia, Model model) {
        
        return incidenciaService.añadirIncidencia(incidencia, model);
    }
    
    @GetMapping("/mirarListadoAbiertas")
    public String mirarListadoAbiertas(Model model) {
        
        incidenciaService.mostrarListaIncidenciasAbiertas(model);
        return "vistaListadoAbierto";
    }
    
    @GetMapping("/modificarIncidencia/{id}")
    public String modificarInci(
            @PathVariable Long id, //path pq el id va en la ruta 
            Model model) {
        
        return incidenciaService.prepararModificarIncidencia(id, model); //y preparo la modif con ese id

    }
    
    @PostMapping("/modificarIncidencia")
    public String modifSave(Incidencia incidencia) {
        
        return incidenciaService.modificarInciSave(incidencia);
    }
    
    @GetMapping("/prepararBorrado/{id}")
    public String prepararBorrado(
            @PathVariable Long id, Model model) {
        
        return incidenciaService.prepararBorrado(id, model);
        
    }
    
    @GetMapping("/borrarInci/{id}")
    public String borrarIncidencia(
            @PathVariable Long id, Model model) {
        
        return incidenciaService.borrarIncidencia(id);
        
    }
    
    @GetMapping("/mirarListadoCerradas")
    public String mirarListadoCerradas(Model model) {
        
        incidenciaService.mostrarListaCerradas(model);
        
        return "vistaListadoCerrado";
    }
}
