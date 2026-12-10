/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package exercisiCrudIncidencias.services;

import exercisiCrudIncidencias.domain.Incidencia;
import org.springframework.ui.Model;

/**
 *
 * @author Sandy
 */
public interface IncidenciaService {

    //para mostrar el listado de todas las incidencias
    void mostrarListaIncidenciasAbiertas(Model model);

    String comprobarLogin(String user, String passw, Model model);

    Incidencia buscaIncidenciaxId(Long id);

    String preparaInciVacia(Model model);

    String añadirIncidencia(Incidencia incidencia, Model model);

    String prepararModificarIncidencia(Long id, Model model);

    String modificarInciSave(Incidencia incidencia);

    String prepararBorrado(Long id, Model model);

    String borrarIncidencia(Long id);

    void mostrarListaCerradas(Model model);
}
