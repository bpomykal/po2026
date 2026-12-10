package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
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

    private Samochod samochod = new Samochod(
            new Silnik("BMW", "M54", 6500),
            new SkrzyniaBiegow("ZF", "6HP", 6, new Sprzeglo("Sachs", "Standard")),
            new Pozycja(0, 0),
            "KR 12345", "BMW E46", 230.0
    );

    @FXML
    public void initialize() {
        refresh();
    }

    private void refresh() {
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

    @FXML
    private void onWlaczButton() {
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onWylaczButton() {
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onZwiekszBiegButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onZmniejszBiegButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onDodajGazuButton() {
        samochod.getSilnik().zwiekszObroty(300);
        refresh();
    }

    @FXML
    private void onUjmijGazuButton() {
        samochod.getSilnik().zmniejszObroty(300);
        refresh();
    }

    @FXML
    private void onNacisnijSprzegloButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onZwolnijSprzegloButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }
}