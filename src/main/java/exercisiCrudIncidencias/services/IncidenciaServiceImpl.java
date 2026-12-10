/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercisiCrudIncidencias.services;

import exercisiCrudIncidencias.DAO.IncidenciaDAO;
import exercisiCrudIncidencias.DAO.TrabajadorDAO;
import exercisiCrudIncidencias.domain.Incidencia;
import exercisiCrudIncidencias.domain.Trabajador;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

/**
 *
 * @author Sandy
 */
@Service
public class IncidenciaServiceImpl implements IncidenciaService {

    @Autowired
    private IncidenciaDAO incidenciaDAO; //aqui estaran varios metodos que usare del repositorio, lo instancio

    @Autowired
    private TrabajadorDAO trabajadorDAO;

    @Override
    public String comprobarLogin(String user, String passw, Model model) { //verificar si el login es el que pido
        if (user.equals("admin") && passw.equals("admin")) {
            return "redirect:/paginaInicio";
        }
        model.addAttribute("error", "Usuario o contraseña incorrecto");
        return "vistaLogin"; //ver q retornar
    }

    @Override
    public String preparaInciVacia(Model model) {
        model.addAttribute("incidencia", new Incidencia());
        List<Trabajador> lista = trabajadorDAO.findAll(); //1ra vez, se añade pq ahora recibe la lista de los trabajadores al creer la incidencia 

        model.addAttribute("trabajadoresLista", lista);
        return "vistaFormularioAñadir";
    }

    @Override
    public String añadirIncidencia(Incidencia incidencia, Model model) { //sacare datos del formualrio apra rellenarlos aquiu

        incidencia.setFechaApertura(LocalDateTime.now()); //para meter la fecha y hroa en el formulario
        incidencia.setEstado("ABIERTO");
        incidenciaDAO.save(incidencia); //q se guarde 
        model.addAttribute("msjBien", "Incidencia creada");

        return "vistaInicio";
    }

    @Override
    public Incidencia buscaIncidenciaxId(Long id) { //busca si hay o no por el ID
        return incidenciaDAO.findById(id).orElse(null);

    }

    @Override
    public void mostrarListaIncidenciasAbiertas(Model model) {
        List<Incidencia> listOpen = incidenciaDAO.findByEstadoOrEstado("ABIERTO", "EN PROCESO");
        model.addAttribute("incidenciasAbiertas", listOpen);
    }

    @Override
    public void mostrarListaCerradas(Model model) {
        List<Incidencia> listClose = incidenciaDAO.findByEstado("CERRADO");
        model.addAttribute("incidenciasCerradas", listClose);
    }

    @Override
    public String prepararModificarIncidencia(Long id, Model model) {
        Incidencia incidencia = incidenciaDAO.findById(id).orElse(null);
        model.addAttribute("incidencia", incidencia);
        List<Trabajador> listaTrabajadores = trabajadorDAO.findAll(); //para pdoer modificar el trabajor
        model.addAttribute("trabajadoresLista", listaTrabajadores);
        return "vistaFormularioModificar";
    }

    @Override
    public String modificarInciSave(Incidencia incidencia) {
        //para distingui del obj del formulario y el de la db con los datos viejos
        Incidencia inciOriginal = incidenciaDAO.findById(incidencia.getId()).orElse(null);

        if (inciOriginal.getEstado().equals("CERRADO")) { //si ya esta cerrada NO SE MODIFICA  
            return "redirect:/mirarListadoCerradas";        //TE SACO DE AQUI BYE
        }
        inciOriginal.setTitulo(incidencia.getTitulo());
        inciOriginal.setDescripcion(incidencia.getDescripcion());
        inciOriginal.setPrioridad(incidencia.getPrioridad());
        inciOriginal.setEstado(incidencia.getEstado());
        inciOriginal.setTrabajador(incidencia.getTrabajador()); //ahora traigo al trabajor del formulario inical,para modificarl

        //y si la moficiaron a cerrrado
        if (inciOriginal.getEstado().equals("CERRADO")) {

            inciOriginal.setFechaCierre(LocalDateTime.now());

            //duraicon y beewen oara calcualr entre dos fechas/hroa
            Duration duracionFinal = Duration.between(inciOriginal.getFechaApertura(), inciOriginal.getFechaCierre());

            Long horas = duracionFinal.toHours();
            Long mins = duracionFinal.toMinutes() % 60; //me quedo con los min q sobra al formar una hora

            inciOriginal.setTiempoResolucion(horas + " horas " + mins + " minutos ");
            
        }

        incidenciaDAO.save(inciOriginal);

        return "redirect:/mirarListadoAbiertas";
    }

    @Override
    public String prepararBorrado(Long id, Model model) {

        Incidencia incidencia = incidenciaDAO.findById(id).orElse(null);
        model.addAttribute("incidencia", incidencia);

        return "vistaConfirmarBorrado";
    }

    @Override
    public String borrarIncidencia(Long id) {

        incidenciaDAO.deleteById(id);

        return "redirect:/mirarListadoAbiertas"; //url de controller

    }

}
