package com.th.cmu.UPBEAT.service;
import com.th.cmu.UPBEAT.model.*;
import com.th.cmu.UPBEAT.parser.*;
import com.th.cmu.UPBEAT.model.Player;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;

public interface PlayerService {
    public Player createNewPlayer(String name) throws IOException;

    ResponseEntity<Player> getPlayerInfo(String name);

    ResponseEntity<Player> editConstruct(String name, String body);

    List<Player> getPlayersforland();

    void clearPlayers();

    void removePlayer(String name);
}
