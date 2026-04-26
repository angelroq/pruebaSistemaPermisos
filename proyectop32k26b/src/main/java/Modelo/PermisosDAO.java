/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Angel R
 */
public class PermisosDAO {
     // 1. Busca el perfil del usuario
public List<Integer> obtenerAplicacionesPermitidas(int usuid) {
   
    System.out.println("-> Intentando buscar permisos para el ID Usuario: " + usuid);

    int perfilAsignado = buscarPerfilDeUsuario(usuid);
    System.out.println("-> Perfil encontrado (-1 es ninguno): " + perfilAsignado);

    if (perfilAsignado != -1) {
        List<Integer> apps = obtenerAppsPorPerfil(perfilAsignado);
        System.out.println("-> Apps encontradas por perfil: " + apps.size());
        return apps;
    } else {
        List<Integer> apps = obtenerAppsPorUsuarioDirecto(usuid);
        System.out.println("-> Apps encontradas por usuario directo: " + apps.size());
        return apps;
    }
}

    
    public int buscarPerfilDeUsuario(int usuid) {
        String sql = "SELECT Percodigo asignacionperfilusuario WHERE usuid = ?"; 
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuid);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("Percodigo");
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return -1; 
    }

    // 2. Carga aplicaciones asignadas al perfil
    public List<Integer> obtenerAppsPorPerfil(int perCodigo) {
        List<Integer> listaApps = new ArrayList<>();
        String sql = "SELECT Aplcodigo FROM asignacionaplicacionperfil WHERE Percodigo = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, perCodigo);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                listaApps.add(rs.getInt("Aplcodigo"));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return listaApps;
    }

    // 3. Carga aplicaciones directas (AsignacionAplicacionUsuario)
    public List<Integer> obtenerAppsPorUsuarioDirecto(int usucodigo) {
        List<Integer> listaApps = new ArrayList<>();
        String sql = "SELECT Aplcodigo FROM asignacionaplicacionusuarios WHERE usuid = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usucodigo);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                listaApps.add(rs.getInt("Aplcodigo"));
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return listaApps;
    }

}
