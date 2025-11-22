package atividadesfx.contaluz;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ContaController {

    // Campo do nome do cliente
    @FXML
    private TextField txtNomeCliente;

    // Campo do consumo (kWh)
    @FXML
    private TextField txtConsumo;

    // ComboBox para o tipo de residência
    @FXML
    private ComboBox<String> cbTipo;

    // Label onde o resultado final será exibido
    @FXML
    private Label lblResultado;

    // Botão calcular
    @FXML
    private Button btnCalcular;


    // Inicializa a interface
    @FXML
    protected void initialize() {

        // Preenche o ComboBox
        cbTipo.getItems().addAll(
                "Residencial", "Comercial",
                "Industrial"
        );
    }


    // botão CALCULAR
    @FXML
    private void calcularConta() {
        try {

            // Lê o nome
            String nome = txtNomeCliente.getText().trim();

            // consumo como número
            String consumoTexto = txtConsumo.getText().trim();

            // Valida nome vazio
            if (nome.isEmpty()) {
                lblResultado.setText("Digite o nome do cliente.");
                return;
            }

            // Valida consumo vazio
            if (consumoTexto.isEmpty()) {
                lblResultado.setText("Digite o consumo em kWh.");
                return;
            }

            // Converte consumo para número
            double consumo = Double.parseDouble(consumoTexto);

            if (consumo <= 0) {
                lblResultado.setText("O consumo deve ser maior que zero.");
                return;
            }

            // Lê o tipo selecionado
            String tipo = cbTipo.getSelectionModel().getSelectedItem();

            // Valida se o usuário escolheu um tipo
            if (tipo == null) {
                lblResultado.setText("Selecione o tipo de residência.");
                return;
            }

            // Define a tarifa por tipo
            double tarifa = 0;

            switch (tipo) {
                case "Residencial":
                    tarifa = 0.60;
                    break;

                case "Comercial":
                    tarifa = 0.48;
                    break;

                case "Industrial":
                    tarifa = 0.75;
                    break;
            }

            // Cálculo do valor final
            double valorFinal = consumo * tarifa;

            // Formata a mensagem final com duas casas decimais
            String mensagem = String.format("Cliente: %s — Tipo: %s — Consumo: %.0f kWh — Valor: R$ %.2f", nome, tipo, consumo, valorFinal);

            // Exibe o resultado
            lblResultado.setText(mensagem);


        } catch (NumberFormatException e) {
            lblResultado.setText("Erro: Digite um valor numérico válido para consumo.");
        }
    }
}