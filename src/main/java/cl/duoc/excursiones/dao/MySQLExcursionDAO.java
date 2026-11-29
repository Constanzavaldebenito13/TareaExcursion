package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.conexion.ConexionBD;
import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySQLExcursionDAO implements ExcursionDAO{


    private static final String SQL_SELECT_ALL="SELECT * FROM excursion";

    private static final String SQL_INSERT_TREKKING="INSERT INTO excursion (id_tipo,codigo,participantes,distancia_km,desnivel_metros,guia_bilingue,seguro_incluido) VALUES (1,?,?,?,?,?,?)";

    private static final String SQL_INSERT_KAYAK="INSERT INTO excursion (id_tipo,codigo,participantes,distancia_km,duracion_horas) VALUES (2,?,?,?,?)";

    private static final String SQL_UPDATE_TREKKING="UPDATE excursion SET codigo=?,participantes=?,distancia_km=?,desnivel_metros=?,guia_bilingue=?,seguro_incluido=? WHERE id=?";

    private static final String SQL_UPDATE_KAYAK="UPDATE excursion SET codigo=?,participantes=?,distancia_km=?,duracion_horas=? WHERE id=?";

    private static final String SQL_DELETE="DELETE FROM excursion WHERE id=?";

    @Override
    public List<Excursion> obtenerTodos() throws PersistenciaException {
        ArrayList<Excursion> excursiones=new ArrayList<>();
        try(Connection con = ConexionBD.getConnection();
        PreparedStatement ps= con.prepareStatement(SQL_SELECT_ALL);
        ){
            ResultSet rs= ps.executeQuery();
            while (rs.next()){
                excursiones.add(ExcursionMapper.mapear(rs));
            }
        }catch(SQLException e){
            throw  new PersistenciaException("Error al obtener excursiones: " + e.getMessage(), e);
        }
        return  excursiones;
    }

    @Override
    public void insertar(Excursion excursion) throws PersistenciaException {
        String sql;
        if(excursion instanceof Trekking){
            sql = SQL_INSERT_TREKKING;
        }else{
            sql = SQL_INSERT_KAYAK;
        }

        try(Connection con=ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

        ){
                ps.setString(1,excursion.getCodigo());
                ps.setInt(2,excursion.getParticipantes());
                ps.setDouble(3,excursion.getDistanciaKm());

                if(excursion instanceof Trekking){
                    Trekking trekking = (Trekking) excursion;
                    ps.setDouble(4,trekking.getDesnivelMetros());
                    ps.setBoolean(5,trekking.isGuiaBilingue());
                    ps.setBoolean(6,trekking.isSeguroIncluido());

                }else{
                    Kayak kayak = (Kayak) excursion;
                    ps.setDouble(4,kayak.getDuracionHoras());
                }
                ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar excursion: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Excursion excursion) throws PersistenciaException {
            String sql;
            if(excursion instanceof Trekking){
                sql = SQL_UPDATE_TREKKING;
            }else {
                sql = SQL_UPDATE_KAYAK;
            }

                try(
                    Connection con = ConexionBD.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql);
            ){
                ps.setString(1,excursion.getCodigo());
                ps.setInt(2,excursion.getParticipantes());
                ps.setDouble(3, excursion.getDistanciaKm());
                if(excursion instanceof Trekking){
                    Trekking trekking = (Trekking) excursion;
                    ps.setDouble(4,trekking.getDesnivelMetros());
                    ps.setBoolean(5,trekking.isGuiaBilingue());
                    ps.setBoolean(6,trekking.isSeguroIncluido());
                    ps.setInt(7, excursion.getId());

                }else{
                    Kayak kayak = (Kayak) excursion;
                    ps.setDouble(4,kayak.getDuracionHoras());
                    ps.setInt(5,excursion.getId());
                }
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al actualizar excursion: " + e.getMessage(), e);
            }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(SQL_DELETE);
        ){
            ps.setInt(1,id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar excursion: " + e.getMessage(), e);
        }
    }


}
