package sk.tuke.kpi.oop.game.openables;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;

public class Door extends AbstractActor implements Openable, Usable<Actor> {
    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class); // Topic for door opened
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class); // Topic for door closed

    private boolean open;
    private final MapTile[] tiles;

    public enum Orientation {
        HORIZONTAL, VERTICAL
    }

    private Orientation orientation;



    public Door(String name, Orientation orientation) {
        super(name);
        this.open = false;
        this.orientation = orientation;

        // Choose animation based on orientation
        setAnimation(orientation == Orientation.VERTICAL
            ? new Animation("sprites/vdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE_REVERSED)
            : new Animation("sprites/hdoor.png", 32, 16, 0.1f, Animation.PlayMode.ONCE_REVERSED)
        );

        this.tiles = new MapTile[2];
    }

    @Override
    public void open() {
        if (open) return;

        this.open = true;
        getAnimation().setPlayMode(Animation.PlayMode.ONCE);
        getAnimation().play();

        setTileType(MapTile.Type.CLEAR);

        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(DOOR_OPENED, this);
        }
    }

    @Override
    public void close() {
        if (!open) return;

        this.open = false;
        getAnimation().setPlayMode(Animation.PlayMode.ONCE_REVERSED);
        getAnimation().play();

        setTileType(MapTile.Type.WALL);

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

        // Determine map tiles for the door
        var map = scene.getMap();
        int tileX = getPosX() / 16;
        int tileY = getPosY() / 16;

        if (orientation == Orientation.VERTICAL) {
            tiles[0] = map.getTile(tileX, tileY);
            tiles[1] = map.getTile(tileX, tileY + 1);
        } else { // HORIZONTAL
            tiles[0] = map.getTile(tileX, tileY);
            tiles[1] = map.getTile(tileX + 1, tileY);
        }

        // Initial state: set tiles as walls
        setTileType(MapTile.Type.WALL);
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }
}
