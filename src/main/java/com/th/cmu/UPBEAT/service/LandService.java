package com.th.cmu.UPBEAT.service;
import com.th.cmu.UPBEAT.model.*;
import com.th.cmu.UPBEAT.parser.*;

import com.th.cmu.UPBEAT.*;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.List;

public interface LandService {
    Land createNewLand(List<Player> players) throws IOException;
    ResponseEntity<Land> getLandInfo(List<Player> playersforland) throws IOException;
    void parse(ResponseEntity<Player> playerInfo, List<Player> players) throws Parser.SyntaxError, EvalError, IOException, ActionCmd.ParsingInterruptedException;
    void clearLands();
}
