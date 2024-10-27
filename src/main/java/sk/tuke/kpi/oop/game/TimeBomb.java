package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

import sk.tuke.kpi.gamelib.actions.Wait;


import java.util.Objects;

public class TimeBomb extends AbstractActor {
    private float countdownTime;
    private boolean activated;
    private Animation bombAnimation;
    private Animation activatedBombAnimation;
    private Animation explosionAnimation;

    public TimeBomb(float countdownTime) {
        this.countdownTime = countdownTime;
        this.activated = false;
        float frameDuration = countdownTime/6;
        this.bombAnimation = new Animation("sprites/bomb.png");
        this.activatedBombAnimation = new Animation("sprites/bomb_activated.png", 16, 16, frameDuration);
        this.explosionAnimation = new Animation("sprites/small_explosion.png", 16, 16, 0.1f, Animation.PlayMode.ONCE);

        setAnimation(bombAnimation);
    }

    public void activate() {
        if (!activated) {
            activated = true;
            setAnimation(activatedBombAnimation);
            new ActionSequence<>(
                new Wait<>(this.countdownTime),
                new Invoke<>(this::detonate),
                new When<>(
                    () -> explosionAnimation.getCurrentFrameIndex() == explosionAnimation.getFrameCount() - 1,
                    new Invoke<>(() -> Objects.requireNonNull(getScene()).removeActor(this))
                )
        ).scheduleFor(this);
        }
    }

    public boolean isActivated() {
        return activated;
    }

    protected void detonate() {
        this.setAnimation(explosionAnimation);
    }

}
