package com.ias.statepattern.remotecontrol;

public class RadioMode extends RemoteControlState {
    public RemoteMode mode = RemoteMode.RADIO;

    @Override
    public void togglePower() {
        super.on = !super.on;
    }

    @Override
    public void volumeUp() {
        super.volume = super.volume + 1;
    }

    @Override
    public void volumeDown() {
        super.volume = super.volume - 1;
    }

    @Override
    public int getVolume() {
        return super.volume;
    }

    @Override
    public boolean isOn() {
        return super.on;
    }
}
