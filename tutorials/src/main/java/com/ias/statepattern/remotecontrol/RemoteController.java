package com.ias.statepattern.remotecontrol;

public class RemoteController {
    private RemoteControlState mode;

    public RemoteController() {
        this.mode = new TVMode();
    }

    public RemoteControlState getMode() {
        return mode;
    }

    public void setMode(RemoteMode mode) {
        this.mode = RemoteControlStateFactory.createRemoteControlState(mode);
    }

    public void volumeUp() {
        this.mode.volumeUp();
    }

    public void volumeDown() {
        this.mode.volumeDown();
    }

    public void togglePower() {
        this.mode.togglePower();
    }

    public int getVolume() {
        return this.mode.getVolume();
    }

    public void isOn() {
        this.mode.isOn();
    }

    @Override
    public String toString() {
        return this.mode.toString();
    }
}
