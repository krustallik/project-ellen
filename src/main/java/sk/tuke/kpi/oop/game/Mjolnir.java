package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;

public class Mjolnir extends Hammer {


    public Mjolnir() {

        super();
        this.setUsageCountMjolnir(4);
    }

    private void setUsageCountMjolnir(int count) {
        super.setUsageCount(count);
    }
}
