package com.ias.statepattern.remotecontrol;

public class RemoteControlStateFactory {
    public static RemoteControlState createRemoteControlState(RemoteMode mode) {
        switch (mode) {
            case DVD:
                return new DVDMode();
            case RADIO:
                return new RadioMode();
            case TV:
                return new TVMode();
            default:
                System.err.println("Invalid mode provided");
                return null;
        }
    }
}
