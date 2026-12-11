package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    // Panel Samochód
    @FXML private TextField modelTextField;
    @FXML private TextField nrRejestracyjnyTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    // Panel Skrzynia Biegów
    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;

    // Panel Silnik
    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button ujmijGazuButton;

    // Panel Sprzęgło
    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField stanSprzeglaTextField;
    @FXML private Button nacisnijSprzegloButton;
    @FXML private Button zwolnijSprzegloButton;

    // Górny pasek i mapa
    @FXML private ComboBox<Samochod> samochodComboBox;
    @FXML private Button dodajNowyButton;
    @FXML private Button usunButton;
    @FXML private Pane mapaPane;
    @FXML private ImageView carImageView;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize() {
        samochody.add(new Samochod(
                new Silnik("BMW", "M54", 6500),
                new SkrzyniaBiegow("ZF", "6HP", 6, new Sprzeglo("Sachs", "Standard")),
                new Pozycja(0, 0),
                "KR 12345", "BMW E46", 230.0
        ));

        samochody.add(new Samochod(
                new Silnik("Audi", "2.0 TFSI", 7000),
                new SkrzyniaBiegow("VAG", "DSG", 7, new Sprzeglo("LuK", "Sport")),
                new Pozycja(0, 0),
                "KR 67890", "Audi A4", 240.0
        ));

        samochody.add(new Samochod(
                new Silnik("Fiat", "1.2 Fire", 5500),
                new SkrzyniaBiegow("Fiat", "C514", 5, new Sprzeglo("Valeo", "Standard")),
                new Pozycja(0, 0),
                "KRA 11223", "Fiat Panda", 165.0
        ));

        samochodComboBox.setItems(samochody);
        samochodComboBox.getSelectionModel().selectFirst();
        samochod = samochodComboBox.getSelectionModel().getSelectedItem();

        samochodComboBox.setOnAction(event -> {
            samochod = samochodComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            wyczyscPola();
            return;
        }

        // 1. Dane główne samochodu
        modelTextField.setText(samochod.getModel());
        nrRejestracyjnyTextField.setText(samochod.getNrRejest());
        wagaTextField.setText("-");
        predkoscTextField.setText(String.format("%.1f", samochod.getAktualnaPredkosc()));

        // 2. Skrzynia biegów
        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        odswiezKomponent(skrzynia, skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(skrzynia.getAktualnyBieg()));

        // 3. Silnik
        Silnik silnik = samochod.getSilnik();
        odswiezKomponent(silnik, silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        // 4. Sprzęgło
        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        odswiezKomponent(sprzeglo, sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        stanSprzeglaTextField.setText(sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        // 5. Pozycja ikony na mapie
        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    private void odswiezKomponent(Komponent k, TextField nazwaField, TextField cenaField, TextField wagaField) {
        nazwaField.setText(k.getProducent() + " " + k.getModel());
        cenaField.setText("-");
        wagaField.setText("-");
    }

    private void wyczyscPola() {
        modelTextField.clear();
        nrRejestracyjnyTextField.clear();
        wagaTextField.clear();
        predkoscTextField.clear();
        skrzyniaNazwaTextField.clear();
        skrzyniaCenaTextField.clear();
        skrzyniaWagaTextField.clear();
        biegTextField.clear();
        silnikNazwaTextField.clear();
        silnikCenaTextField.clear();
        silnikWagaTextField.clear();
        obrotyTextField.clear();
        sprzegloNazwaTextField.clear();
        sprzegloCenaTextField.clear();
        sprzegloWagaTextField.clear();
        stanSprzeglaTextField.clear();
    }

    @FXML
    private void onWlaczButton() {
        if (samochod == null) return;
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onWylaczButton() {
        if (samochod == null) return;
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onZwiekszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onZmniejszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onDodajGazuButton() {
        if (samochod == null) return;
        samochod.getSilnik().zwiekszObroty(300);
        refresh();
    }

    @FXML
    private void onUjmijGazuButton() {
        if (samochod == null) return;
        samochod.getSilnik().zmniejszObroty(300);
        refresh();
    }

    @FXML
    private void onNacisnijSprzegloButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onZwolnijSprzegloButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    @FXML
    private void onUsunButton() {
        if (samochod == null) return;
        samochody.remove(samochod);
        samochodComboBox.getSelectionModel().selectFirst();
        samochod = samochodComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}