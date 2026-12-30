package com.sample;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sprinkler {

    private Room room;
    private boolean on = false;

    public Sprinkler(Room room) {
        this.room = room;
    }
}
