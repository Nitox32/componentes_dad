package marcocoche;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class DashboardController {

    @FXML private ToggleButton engineToggle;
    @FXML private RadioButton rbEco;
    @FXML private RadioButton rbComfort;
    @FXML private RadioButton rbSport;
    @FXML private Label speedLabel;
    @FXML private Label statusLabel;
    @FXML private Button pedalButton;
    @FXML private barraprogreso.BarraProgreso speedometer;
    @FXML private checkbutton.CheckButton seatBeltCheck;

    @FXML
    public void initialize() {
        initBindings();
    }

    // 🔗 EL PEDAL SE CONTROLA SOLO AQUÍ
    private void initBindings() {
        pedalButton.disableProperty().bind(
            seatBeltCheck.selectedProperty().not()
                .or(engineToggle.selectedProperty().not())
        );
    }

    @FXML
    private void handleEngineToggle() {
        if (engineToggle.isSelected()) {
            engineToggle.setText("ENGINE ON");
            engineToggle.setStyle("-fx-base: #cc0000; -fx-text-fill: white; -fx-font-weight: bold;");
            statusLabel.setText("Motor al ralentí. Listo para acelerar.");
        } else {
            engineToggle.setText("ENGINE START");
            engineToggle.setStyle("-fx-base: #555555; -fx-text-fill: white; -fx-font-weight: bold;");
            statusLabel.setText("Motor apagado.");
            resetSpeedometer();
        }
    }

    @FXML
    private void handlePedal() {

        if ("FRENAR".equals(pedalButton.getText())) {
            handleBrake();
            return;
        }

        int sleepTime = 50;
        String modeText = "Confort";

        if (rbEco.isSelected()) {
            sleepTime = 100;
            modeText = "Eco";
        } else if (rbSport.isSelected()) {
            sleepTime = 15;
            modeText = "Sport+";
        }

        statusLabel.setText("Acelerando en modo " + modeText + "...");
        toggleControls(true);

        AccelerationTask task = new AccelerationTask(sleepTime);

        speedometer.progressProperty().bind(task.progressProperty());
        task.messageProperty().addListener(
            (o, oldMsg, newMsg) -> speedLabel.setText(newMsg)
        );

        task.setOnSucceeded(ev -> {
            statusLabel.setText("Velocidad Máxima Alcanzada.");
            pedalButton.setText("FRENAR");
        });

        new Thread(task).start();
    }

    private void handleBrake() {
        resetSpeedometer();
        statusLabel.setText("Vehículo detenido.");
        pedalButton.setText("PISAR ACELERADOR");
        toggleControls(false);
    }

    private void resetSpeedometer() {
        speedometer.progressProperty().unbind();
        speedometer.setProgress(0);
        speedLabel.setText("0 km/h");
    }


    private void toggleControls(boolean disable) {
        seatBeltCheck.setDisable(disable);
        engineToggle.setDisable(disable);
        rbEco.setDisable(disable);
        rbComfort.setDisable(disable);
        rbSport.setDisable(disable);
    }
}
