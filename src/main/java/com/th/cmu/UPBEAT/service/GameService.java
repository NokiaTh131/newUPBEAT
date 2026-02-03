package com.th.cmu.UPBEAT.service;
import com.th.cmu.UPBEAT.model.*;
import com.th.cmu.UPBEAT.parser.*;


import com.th.cmu.UPBEAT.parser.EvalError;
import com.th.cmu.UPBEAT.parser.Parser;
import com.th.cmu.UPBEAT.model.Player;
import com.th.cmu.UPBEAT.model.Land;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public interface GameService {
    void startState(int totalPlayers, List<Player> players, Land l) throws Parser.SyntaxError, EvalError, IOException;//wait till all player ready and process Turn
    void playerReady();//increase player till ready
    AtomicInteger getReady();
    void resetGame();
}
