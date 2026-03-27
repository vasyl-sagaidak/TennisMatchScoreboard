package model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class MatchScore {

    private Player player1;
    private Player player2;

    private int player1Sets;
    private int player2Sets;

    private int player1Games;
    private int player2Games;

    private int player1Points;
    private int player2Points;

    private boolean tieBreak;

    private boolean player1Advantage;
    private boolean player2Advantage;
}
