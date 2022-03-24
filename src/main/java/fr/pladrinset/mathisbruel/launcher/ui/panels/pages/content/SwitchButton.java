package fr.pladrinset.mathisbruel.launcher.ui.panels.pages.content;

import fr.pladrinset.mathisbruel.launcher.Launcher;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class SwitchButton extends HBox  {
    private final Label label = new Label();
    private final Button button = new Button();

    private SimpleBooleanProperty switchedOn = new SimpleBooleanProperty(false);
    public SimpleBooleanProperty switchOnProperty() { return switchedOn; }

    private void init(String stat, boolean stat2) {

        label.setText(stat);

        getChildren().addAll(label, button);
        button.setOnAction((e) -> {
            switchedOn.set(!switchedOn.get());
        });
        label.setOnMouseClicked((e) -> {
            switchedOn.set(!switchedOn.get());
        });
        setStyle(stat2);
        bindProperties();
    }

    private void setStyle(boolean stat) {
        //Default Width
        if(stat == false){
            setWidth(80);
            label.setAlignment(Pos.CENTER);
            setStyle("-fx-background-color: grey; -fx-text-fill:black; -fx-background-radius: 4;");
            setAlignment(Pos.CENTER_LEFT);
        }else{
            setWidth(80);
            label.setAlignment(Pos.CENTER);
            setStyle("-fx-background-color: green; -fx-text-fill:black; -fx-background-radius: 4;");
            setAlignment(Pos.CENTER_LEFT);
        }
    }

    private void bindProperties() {
        label.prefWidthProperty().bind(widthProperty().divide(2));
        label.prefHeightProperty().bind(heightProperty());
        button.prefWidthProperty().bind(widthProperty().divide(2));
        button.prefHeightProperty().bind(heightProperty());
    }

    public SwitchButton(String str, boolean stat) {
        init(str, stat);
        switchedOn.addListener((a,b,c) -> {
            if (c) {
                label.setText("ON");
                setStyle("-fx-background-color: green; -fx-text-fill:black; -fx-background-radius: 4;");
                label.toFront();
                Launcher.getInstance().app.setStylesheetPath("css/app_dark.css");
            }
            else {
                label.setText("OFF");
                setStyle("-fx-background-color: grey; -fx-text-fill:black; -fx-background-radius: 4;");
                Launcher.getInstance().app.setStylesheetPath("css/app.css");
                button.toFront();
            }
        });
    }
}