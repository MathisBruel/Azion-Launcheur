package fr.pladrinset.mathisbruel.launcher.ui.panel;

import fr.pladrinset.mathisbruel.launcher.ui.PanelManager;
import javafx.scene.layout.GridPane;

public interface IPanel {
    void init(PanelManager panelManager);
    GridPane getLayout();
    void onShow();
    String getName();
    String getStylesheetPath();
}
