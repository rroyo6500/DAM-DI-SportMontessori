package net.rroyo.sportmontessori.controller;

import net.rroyo.sportmontessori.model.SportModel;
import net.rroyo.sportmontessori.view.SportsMontessori;

public class SportController {

    private final SportModel model;
    private final SportsMontessori view;

    public SportController(SportModel model, SportsMontessori view) {
        this.model = model;
        this.view = view;
    }
}
