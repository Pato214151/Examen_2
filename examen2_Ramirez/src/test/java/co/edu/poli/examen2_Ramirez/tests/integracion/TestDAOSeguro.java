package co.edu.poli.examen2_Ramirez.tests.integracion;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import co.edu.poli.examen2_Ramirez.modelo.Asegurado;
import co.edu.poli.examen2_Ramirez.modelo.Seguro;
import co.edu.poli.examen2_Ramirez.modelo.SeguroVida;
import co.edu.poli.examen2_Ramirez.modelo.SeguroVehiculo;
import co.edu.poli.examen2_Ramirez.servicios.DAOSeguro;

public class TestDAOSeguro {

    DAOSeguro dao = new DAOSeguro();

    @Test
    void create_seguroVehiculo_y_readone() throws Exception {
        Asegurado asegurado = new Asegurado("A001", "Julian Ramirez");

        SeguroVehiculo sv = new SeguroVehiculo(
                "TEST-001", "2025-12-25", true, asegurado, "Toyota");

        String result = dao.create(sv);
        assertTrue(result.contains("guardado"));

        Seguro s = dao.readone("TEST-001");
        assertNotNull(s);
        assertTrue(s instanceof SeguroVehiculo);
        assertEquals("Toyota", ((SeguroVehiculo) s).getMarca());
    }

    @Test
    void create_seguroVida_y_readone() throws Exception {
        Asegurado asegurado = new Asegurado("A001", "Julian Ramirez");

        SeguroVida sv = new SeguroVida(
                "TEST-002", "2025-12-25", true, asegurado, "Ana Ramirez");

        String result = dao.create(sv);
        assertTrue(result.contains("guardado"));

        Seguro s = dao.readone("TEST-002");
        assertNotNull(s);
        assertTrue(s instanceof SeguroVida);
        assertEquals("Ana Ramirez", ((SeguroVida) s).getBeneficiario());
    }

    @Test
    void readone_noExiste() throws Exception {
        Seguro s = dao.readone("NO-EXISTE-999");
        assertNull(s);
    }
}
