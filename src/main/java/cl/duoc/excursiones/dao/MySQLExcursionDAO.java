package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.model.Excursion;

import java.util.List;

public class MySQLExcursionDAO implements ExcursionDAO{


    private static final String SQL_SELECT_ALL="SELEC * FROM excursion";

    private static final String SQL_INSERT_KAYAK="INSERT INTO excursion (id_tipo,codigo,)";

    private static final String SQL_INSERT_TREKKING="INSERT INTO";

    private static final String SQL_UPDATE_KAYAK="UPDATE SET";

    private static final String SQL_UPDATE_TREKKING="UPDATE SET";

    private static final String SQL_DELETE="DELETE FROM WHERE";

    @Override
    public List<Excursion> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Excursion excursion) throws PersistenciaException {

    }

    @Override
    public void actualizar(Excursion excursion) throws PersistenciaException {

    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

    }
}
