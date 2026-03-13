/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rubicclock;

/**
 *
 * @author knoxy
 */
public final class Clock {
    private int hour;

    public Clock(int hour) {
        setHour(hour);
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int h) {
        if (h < 1 || h > 12) throw new IllegalArgumentException("hour out of range");
        this.hour = h;
    }

    /**
     * increments the clock by one hour, wrapping from 12 to 1
     */
    public void tick() {
        hour = hour % 12 + 1;
    }
}

