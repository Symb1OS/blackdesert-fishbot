package ru.namibios.bdofishbot.bot.service;

import lombok.extern.slf4j.Slf4j;
import ru.namibios.bdofishbot.bot.Touch;
import ru.namibios.bdofishbot.cli.Application;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class RodService {
    public static final int MAX_RODS = 16;
    public static final int LENGTH_ROW_INVENTORY = 8;

    private List<Touch> rods;

    private int current;

    public RodService(int count) {

        log.debug("Fishing rods count: " + count);
        if(count > MAX_RODS){
            throw new IllegalArgumentException("Rod count " + count + ". Max rod count = " + MAX_RODS);
        }

        current = 0;

        this.rods = new ArrayList<>();

        int x = Application.getInstance().ROD_START_X();
        int y = Application.getInstance().ROD_START_Y();

        for (int i = 0; i < count; i++) {
            rods.add(new Touch(x, y));

            x += Application.getInstance().ROD_DX();
            if ((i > 0) && (((i + 1) % LENGTH_ROW_INVENTORY) == 0)) {
                x = Application.getInstance().ROD_START_X();
                y += Application.getInstance().ROD_DY();
            }

        }
    }

    public int getCountAvailableRods(){
        return Application.getInstance().COUNT_ROD() - current;
    }

    public boolean hasNext(){
        return current < rods.size();
    }

    public String getNext(){
        Touch touch = rods.get(current);
        current++;

        return touch.toCommandRod();
    }

}
