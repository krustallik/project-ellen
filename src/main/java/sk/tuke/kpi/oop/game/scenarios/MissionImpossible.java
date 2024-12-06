package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.Energy;

public class MissionImpossible implements SceneListener {


    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);

    }

    public static class Factory implements ActorFactory {

        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
            if (name == null) {
                return null; // Ak je meno null, vráti null
            }

            // Spracovanie Ripleyovej
            if (name.equalsIgnoreCase("ellen")) {
                return new Ripley(); // Predpokladáme existenciu triedy Ellen
            }

            // Spracovanie lekárničky
            if (name.equalsIgnoreCase("energy")) {
                return new Energy(); // Predpokladáme existenciu triedy Energy
            }

            // Pre iné mená vráti null
            return null;
        }

    }
}
