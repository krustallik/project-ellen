package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;
import sk.tuke.kpi.oop.game.tools.FireExtinguisher;
import sk.tuke.kpi.oop.game.tools.Hammer;

public class Reactor extends AbstractActor {

    public Reactor(){
        this.temperature = 0;
        this.damage = 0;
        this.isReactorOn = false;
        this.reactor_extinguished = new Animation("sprites/reactor_extinguished");
        this.offAnimation = new Animation("sprites/reactor.png");
        this.normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        this.brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        updateAnimation(temperature);
    }
    private int temperature;
    private int damage;
    private Light light;
    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation offAnimation;
    private Animation reactor_extinguished;
    private boolean isReactorOn;


    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new PerpetualReactorHeating(1).scheduleFor(this);
    }

    public int getTemperature() {
        return temperature;
    }

    public int getDamage() {
        return damage;
    }

    public void turnOn(){
        isReactorOn = true;
        updateAnimation(temperature);
    }
    public void turnOff(){
        isReactorOn = false;
        updateAnimation(temperature);
    }

    public boolean isRunning(){
        return isReactorOn;
    }

    public void increaseTemperature(int increment) {
        if(damage <100 && increment >0 && isReactorOn) {
            if (damage == 0 && temperature < 2000) {
                temperature += increment;
            } else if (damage < 33) {
                temperature += increment;
            }

            if (damage >= 33 && damage <= 66) {
                temperature += (int) Math.ceil(increment * 1.5);
            } else if (damage > 66 && damage < 100) {
                temperature += increment * 2;
            }
            //najprv pridame teplotu

            if (temperature >= 2000 && temperature <= 6000 && damage < 100) {
                damage = (int) Math.floor((temperature - 2000) * (100.0f / 4000.0f));
            }
            //potom pocitame novy damage

            if (temperature >= 6000 || damage >= 100) {
                temperature = 6000;
                damage = 100;
                isReactorOn = false;
                if (light!=null) {
                    light.setElectricityFlow(false);
                }
            }
            //aby nebola teplota > 6000 a damage >100

            updateAnimation(temperature);
        }
    }


    public void decreaseTemperature(int decrement){
        if(damage < 100 && decrement >0 && isReactorOn && temperature>0) {
            if (damage < 50) {
                temperature -= decrement;
            } else if (damage < 100) {
                temperature -= decrement / 2;
            }
            updateAnimation(temperature);
        }
        if(temperature<0){
            temperature=0; //abz nestalo sa nieco hranicne ako -1
        }
    }

    public void repairWith(Hammer hammer){
        if(hammer != null && damage > 0 && damage <100){
            hammer.use();
            decreaseDamage();

            int newDamage = damage - 50;
            int newTemperature = (int) (2000 + newDamage * (4000.0 / 100.0));

            if(newTemperature < temperature){
                temperature = newTemperature;
            }

            updateAnimation(temperature);
        }
    }

    private void decreaseDamage(){

        damage -=50;
        if(damage<0){
            damage=0;
        }
        // TODO add temperature decreasing
        updateAnimation(temperature);
    }

    public void extinguishWith(FireExtinguisher fireExtinguisher){
        fireExtinguisher.use();
        temperature -=4000;
        updateAnimation(temperature);
    }

    private void updateAnimation(int tempterature) {
        if (isReactorOn && damage < 100) {
            if (temperature <= 4000) {
                setAnimation(normalAnimation);
            } else if (tempterature > 4000 && tempterature < 6000) {
                setAnimation(hotAnimation);
            }
        }
        else if(!isReactorOn && damage<100){
            setAnimation(offAnimation);
        }
        else if(damage==100 && !isReactorOn && tempterature == 6000) {
            setAnimation(brokenAnimation);
        }
        else {
            setAnimation(reactor_extinguished);
        }
    }

    public void addLight(Light light){
        this.light = light;
        this.light.setElectricityFlow(true);
    }

    public void removeLight(){
        this.light.setElectricityFlow(false);
        this.light = null;
    }

}
