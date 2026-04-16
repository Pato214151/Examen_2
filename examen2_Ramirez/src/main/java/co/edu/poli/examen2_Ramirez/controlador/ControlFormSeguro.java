package co.edu.poli.examen2_Ramirez.controlador;

import java.time.LocalDate;
import java.util.List;

import co.edu.poli.examen2_Ramirez.modelo.Asegurado;
import co.edu.poli.examen2_Ramirez.modelo.Seguro;
import co.edu.poli.examen2_Ramirez.modelo.SeguroVida;
import co.edu.poli.examen2_Ramirez.modelo.SeguroVehiculo;
import co.edu.poli.examen2_Ramirez.servicios.DAOAsegurado;
import co.edu.poli.examen2_Ramirez.servicios.DAOSeguro;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class ControlFormSeguro {

	@FXML private Button bttConsulta;
	@FXML private TextField txtSeguro1;
	@FXML private TextArea txtAreaResultado;

	@FXML private Button bttCreacion;
	@FXML private TextField txtSeguro2;
	@FXML private DatePicker datepk1;
	@FXML private ComboBox<Asegurado> cmbAsegurado;
	@FXML private RadioButton radioVida;
	@FXML private RadioButton radioVehiculo;
	@FXML private ToggleGroup tipo;
	@FXML private Label lblExtra;
	@FXML private TextField txtExtra;

	private DAOSeguro daoSeguro;
	private DAOAsegurado daoAsegurado;

	@FXML
	private void initialize() {
		daoSeguro = new DAOSeguro();
		daoAsegurado = new DAOAsegurado();

		datepk1.setValue(LocalDate.now());

		List<Asegurado> lista = new java.util.ArrayList<>();
		try {
			lista = daoAsegurado.readall();
		} catch (Exception e) {
			mostrarAlerta(e.getMessage());
		}
		if (lista != null) cmbAsegurado.getItems().setAll(lista);

				radioVida.selectedProperty().addListener((obs, oldVal, newVal) -> {
			if (newVal) {
				lblExtra.setText("Beneficiario:");
				txtExtra.setPromptText("Nombre del beneficiario");
			}
		});
		radioVehiculo.selectedProperty().addListener((obs, oldVal, newVal) -> {
			if (newVal) {
				lblExtra.setText("Marca:");
				txtExtra.setPromptText("Marca del vehículo");
			}
		});

		txtSeguro1.focusedProperty().addListener((obs, oldVal, newVal) -> {
			if (!newVal) validarNoVacio(txtSeguro1);
		});

		txtSeguro2.focusedProperty().addListener((obs, oldVal, newVal) -> {
			if (!newVal) validarNoVacio(txtSeguro2);
		});
	}

	@FXML
	private void pressConsulta(ActionEvent event) {
		txtAreaResultado.setText("");
		String numero = txtSeguro1.getText().trim();
		if (!numero.isBlank()) {
			try {
				Seguro s = daoSeguro.readone(numero);
				if (s != null)
					txtAreaResultado.setText(s.toString());
				else
					mostrarAlerta("No existe el número de seguro");
			} catch (Exception e) {
				mostrarAlerta(e.getMessage());
			}
		} else {
			mostrarAlerta("Ingrese el número de seguro");
		}
	}

	@FXML
	private void pressCreacion(ActionEvent event) {

		String numero = txtSeguro2.getText().trim();
		if (numero.isEmpty()) {
			mostrarAlerta("Ingrese el número de seguro.");
			return;
		}

		if (datepk1.getValue() == null) {
			mostrarAlerta("Seleccione la fecha de expedición.");
			return;
		}
		String fechaExp = datepk1.getValue().toString();

		Asegurado asegurado = cmbAsegurado.getValue();
		if (asegurado == null) {
			mostrarAlerta("Seleccione un asegurado.");
			return;
		}

		String extra = txtExtra.getText().trim();
		if (extra.isEmpty()) {
			mostrarAlerta("Ingrese el campo: " + lblExtra.getText());
			return;
		}

		Seguro nuevo;
		if (radioVida.isSelected()) {
			nuevo = new SeguroVida(numero, fechaExp, true, asegurado, extra);
		} else {
			nuevo = new SeguroVehiculo(numero, fechaExp, true, asegurado, extra);
		}

		try {
			String resultado = daoSeguro.create(nuevo);
			mostrarAlerta(resultado);
			if (resultado.startsWith("✔")) {
				limpiarFormCrear();
			}
		} catch (Exception e) {
			mostrarAlerta(e.getMessage());
		}
	}

	private void mostrarAlerta(String mensaje) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Resultado");
		alert.setHeaderText(null);
		alert.setContentText(mensaje);
		alert.showAndWait();
	}

	private void limpiarFormCrear() {
		txtSeguro2.clear();
		txtExtra.clear();
		datepk1.setValue(null);
		cmbAsegurado.setValue(null);
		radioVida.setSelected(true);
	}

	private void validarNoVacio(TextField txt) {
		if (txt.getText().trim().isBlank()) {
			txt.setStyle("-fx-border-color: red;");
			Platform.runLater(() -> txt.requestFocus());
		} else {
			txt.setStyle("");
		}
	}
}
