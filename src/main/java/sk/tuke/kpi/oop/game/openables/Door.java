package sk.tuke.kpi.oop.game.openables;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;

public class Door extends AbstractActor implements Openable, Usable<Actor> {
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class); // Téma pre otvorenie dverí
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class); // Téma pre zatvorenie dverí

    private boolean open;
    private final Animation doorAnimation;
    private final MapTile[] tiles;

    public Door() {
        super();
        this.open = false;

        this.doorAnimation = new Animation(
            "sprites/vdoor.png",
            16, 32, 0.1f,
            Animation.PlayMode.ONCE_REVERSED
        );
        setAnimation(this.doorAnimation);

        this.tiles = new MapTile[2];
    }

    @Override
    public void open() {
        if (open) return;

        this.open = true;
        this.doorAnimation.setPlayMode(Animation.PlayMode.ONCE);
        this.doorAnimation.play();

        setTileType(MapTile.Type.CLEAR);

        // Publikovanie správy o otvorení dverí
        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(DOOR_OPENED, this);
        }
    }

    @Override
    public void close() {
        if (!open) return;

        this.open = false;
        this.doorAnimation.setPlayMode(Animation.PlayMode.ONCE_REVERSED);
        this.doorAnimation.play();

        setTileType(MapTile.Type.WALL);

        // Publikovanie správy o zatvorení dverí
        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(DOOR_CLOSED, this);
        }
    }

    @Override
    public boolean isOpen() {
        return open;
    }

    @Override
    public void useWith(Actor actor) {
        if (open) {
            close();
        } else {
            open();
        }
    }

    private void setTileType(MapTile.Type type) {
        for (MapTile tile : tiles) {
            if (tile != null) {
                tile.setType(type);
            }
        }
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);

        // Získanie mapy a dlaždíc pre dvere
        var map = scene.getMap();
        int tileX = getPosX() / 16;
        int tileY = getPosY() / 16;

        tiles[0] = map.getTile(tileX, tileY);
        tiles[1] = map.getTile(tileX, tileY + 1);

        // Východzí stav: dlaždice ako steny
        setTileType(MapTile.Type.WALL);
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }
}
