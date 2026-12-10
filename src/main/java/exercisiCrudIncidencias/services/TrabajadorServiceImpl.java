/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercisiCrudIncidencias.services;

import exercisiCrudIncidencias.DAO.IncidenciaDAO;
import exercisiCrudIncidencias.DAO.TrabajadorDAO;
import exercisiCrudIncidencias.domain.Incidencia;
import exercisiCrudIncidencias.domain.Trabajador;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

/**
 *
 * @author Sandy
 */
@Service
public class TrabajadorServiceImpl implements TrabajadorService {

    @Autowired
    private TrabajadorDAO trabajadorDAO;
    @Autowired
    private IncidenciaDAO incidenciaDAO;

    @Override
    public void mostrarListaTrabajadores(Model model) {
        List<Trabajador> lista = trabajadorDAO.findAll();
        model.addAttribute("trabajadoresLista", lista);
    }

    @Override
    public String preparaTrabajadorVacio(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        return "vistaCrearTrabajador";
    }

    @Override
    public String crearTrabajador(Trabajador trabajador, Model model) {

        trabajador.setFechaAlta(LocalDate.now()); // cuando lo creo le asigno la  fecha
        trabajadorDAO.save(trabajador);//primer guardado real de trabajdor

        return "redirect:/listaTrabajadores";
    }

    @Override
    public String prepararBorradoTrabajador(Long id, Model model) {

        Trabajador trabajador = trabajadorDAO.findById(id).orElse(null);
        model.addAttribute("trabajador", trabajador);
        return "vistaBorrarTrabajador";
    }

    @Override
    public String borrarTrabajador(Long id) {

        Long cantidad = incidenciaDAO.contarIncidenciasTrabajador(id); //comprobacion para ver si tiene incidencia asociada

        if (cantidad > 0) {
            return "redirect:/vistaErrorBorrrarTrabajador";
        }

        trabajadorDAO.deleteById(id); //lo borro realemnte

        return "redirect:/listaTrabajadores";
    }

    @Override
    public String prepararModificarTrabajador(Long id, Model model) {

        Trabajador trabajador = trabajadorDAO.findById(id).orElse(null);
        model.addAttribute("trabajador", trabajador);

        return "vistaModificarTrabajador";

    }

    @Override
    public String modificarTrabajador(Trabajador trabajador) {

        trabajadorDAO.save(trabajador);

        return "redirect:/listaTrabajadores";

    }

    @Override
    public String mostrarEstadisticasTrabajador(Model model) {

        List<Trabajador> listaTrabajadores = trabajadorDAO.findAll();
        List<Long> listaCantidades = new ArrayList<>(); //creo lista de sus cantidades

        for (Trabajador trabajador : listaTrabajadores) {
            Long cantidadCerradas = incidenciaDAO.contarIncidenciasCerradasTrabajador(trabajador.getId());
            listaCantidades.add(cantidadCerradas); //e ncada vuelta añado la cantidad de cerradas a ese id y leugo coinciden en posicion
        }

        model.addAttribute("trabajadoresLista", listaTrabajadores);
        model.addAttribute("cantidadesCerradas", listaCantidades);

        return "vistaEstadisticasTrabajadores";

    }

    @Override
    public String buscarTrabajadorConcreto(Long id, Model model) {
        //Busco UN trabajador por su id
        Trabajador trabajador = trabajadorDAO.findById(id).orElse(null);

        //Si el id no existe, muestro un error
        if (trabajador == null) {
            List<Trabajador> listaTrabajadores = trabajadorDAO.findAll(); //si no existe me quedo ahi mismo con mi lista
            model.addAttribute("trabajadoresLista", listaTrabajadores);
            model.addAttribute("error", "No existe ningún trabajador con ese ID");
            return "vistaListaTrabajadores";
        }

        // si si Mando ese trabajador al HTML
        model.addAttribute("trabajador", trabajador);

        return "vistaConsultarTrabajadorxId";
    }

}
