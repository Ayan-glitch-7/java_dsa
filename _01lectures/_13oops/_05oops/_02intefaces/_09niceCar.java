package _01lectures._13oops._05oops._02intefaces;

public class _09niceCar {
    private _01engine engine;
    private _03media media;

    public _09niceCar() {
        engine = new _07powerEngine();
        media = new _06cdPlayer();
    }

    public _09niceCar(_01engine engine) {
        this.engine = engine;
    }

    public void start() {
        engine.start();
    }

    public void stop() {
        engine.stop();
    }

    public void startMusic() {
        media.start();
    }

    public void stopMusic() {
        media.stop();
    }

    public void upgradeEngine() {
        this.engine = new _08electricEngine();
    }
}
