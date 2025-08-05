package com.ias.statepattern.remotecontrol;

public abstract class RemoteControlState {
    protected boolean on = false;
    protected int volume = 10;

    public abstract void togglePower();
    public abstract void volumeUp();
    public abstract void volumeDown();
    public abstract int getVolume();
    public abstract boolean isOn();

    @Override
    public String toString() {
        return "[on: " + on + ", volume: " + volume + "]";
    }
}
