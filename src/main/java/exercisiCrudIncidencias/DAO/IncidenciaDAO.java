/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package exercisiCrudIncidencias.DAO;

import exercisiCrudIncidencias.domain.Incidencia;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Sandy
 */
public interface IncidenciaDAO extends JpaRepository<Incidencia, Long> {

    List<Incidencia> findByEstadoOrEstado(String estadoOpen, String estadoProcess); //mi propio metodo para llamar por su estado y no a todos

    List<Incidencia> findByEstado(String estado);  //lo mismo pero lo uso para cerrados

    // Esta la uso para saber si tiene cualquier incidencia asociada antes de borrarlo. 
    @Query("SELECT COUNT(i) FROM Incidencia i WHERE i.trabajador.id = :idTrabajador") //:idTrabajador es elcampo vacio q rellenare con el de java 
    Long contarIncidenciasTrabajador(@Param("idTrabajador") Long idTrabajador); //long id sin comillas es el valor de java 
    //Con param cojo valors de java y los meto en :

    
    //Esta la uso para saber CUANTAS incidencias ha cerrado este trabajador
    @Query("SELECT COUNT(i) FROM Incidencia i WHERE i.trabajador.id = :idTrabajador AND i.estado ='CERRADO'  ")
    Long contarIncidenciasCerradasTrabajador(@Param("idTrabajador") Long idTrabajador);


}
