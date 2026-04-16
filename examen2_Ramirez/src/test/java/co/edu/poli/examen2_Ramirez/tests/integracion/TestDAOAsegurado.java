package co.edu.poli.examen2_Ramirez.tests.integracion;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Ramirez.modelo.Asegurado;
import co.edu.poli.examen2_Ramirez.servicios.DAOAsegurado;

public class TestDAOAsegurado {

    @Test
    void readAll_noDebeRetornarNull() throws Exception {
        DAOAsegurado dao = new DAOAsegurado();
        List<Asegurado> lista = dao.readall();
        assertNotNull(lista);
    }

    @Test
    void readAll_listaConDatos() throws Exception {
        DAOAsegurado dao = new DAOAsegurado();
        List<Asegurado> lista = dao.readall();
        assertTrue(lista.size() > 0);
    }

    @Test
    void readAll_objetosValidos() throws Exception {
        DAOAsegurado dao = new DAOAsegurado();
        List<Asegurado> lista = dao.readall();

        if (!lista.isEmpty()) {
            Asegurado a = lista.get(0);
            assertNotNull(a.getId());
            assertNotNull(a.getNombre());
        }
    }
}
