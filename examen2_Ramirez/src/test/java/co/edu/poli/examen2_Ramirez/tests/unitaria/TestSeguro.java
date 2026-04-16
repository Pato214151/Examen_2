package co.edu.poli.examen2_Ramirez.tests.unitaria;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import co.edu.poli.examen2_Ramirez.modelo.Asegurado;
import co.edu.poli.examen2_Ramirez.modelo.SeguroVida;
import co.edu.poli.examen2_Ramirez.modelo.SeguroVehiculo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestSeguro {

	private SeguroVida seguroVida;
	private SeguroVehiculo seguroVehiculo;

	private String resultadoBeneficiario;
	private String resultadoMarca;

	private Asegurado aseguradoPrueba = new Asegurado("A001", "Julian Ramirez");

	// ── Steps SeguroVida ────────────────────────────────────────

	@Given("un seguro vida con numero {string} y beneficiario {string}")
	public void crearSeguroVida(String numero, String beneficiario) {
		seguroVida = new SeguroVida(numero, "2025-01-01", true, aseguradoPrueba, beneficiario);
	}

	@When("obtengo el beneficiario del seguro vida")
	public void obtenerBeneficiario() {
		resultadoBeneficiario = seguroVida.getBeneficiario();
	}

	@Then("el beneficiario deberia ser {string}")
	public void verificarBeneficiario(String esperado) {
		assertEquals(esperado, resultadoBeneficiario);
	}

	// ── Steps SeguroVehiculo ────────────────────────────────────

	@Given("un seguro vehiculo con numero {string} y marca {string}")
	public void crearSeguroVehiculo(String numero, String marca) {
		seguroVehiculo = new SeguroVehiculo(numero, "2025-01-01", true, aseguradoPrueba, marca);
	}

	@When("obtengo la marca del seguro vehiculo")
	public void obtenerMarca() {
		resultadoMarca = seguroVehiculo.getMarca();
	}

	@Then("la marca deberia ser {string}")
	public void verificarMarca(String esperado) {
		assertEquals(esperado, resultadoMarca);
	}

	// ── Steps estado ────────────────────────────────────────────

	@When("bloqueo el seguro")
	public void bloquearSeguro() {
		seguroVida.bloquear();
	}

	@Then("el estado del seguro deberia ser false")
	public void verificarEstadoBloqueado() {
		assertFalse(seguroVida.isEstado());
	}
}
