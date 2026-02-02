package com.th.cmu.UPBEAT.model;
import com.th.cmu.UPBEAT.parser.*;

public enum Direction {
    UP, DOWN,UPLEFT, UPRIGHT, DOWNLEFT, DOWNRIGHT;

    public void prettyPrint(StringBuilder s) {
        s.append(this.name().toLowerCase());
    }
}