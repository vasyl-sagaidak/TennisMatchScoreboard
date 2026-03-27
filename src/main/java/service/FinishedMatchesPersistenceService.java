package service;

import model.Match;
import repository.MatchRepository;

import java.util.List;

public class FinishedMatchesPersistenceService {
    // инкапсулирует чтение и запись законченных матчей в БД
    private final MatchRepository matchRepository = new MatchRepository();

    public void saveFinishedMatch(Match match) {
        matchRepository.save(match);
    }

    public List<Match> findByPlayerName(String name) {
        return matchRepository.findByPlayerName(name);
    }

    public List<Match> getMatchesPage(int page, int size) {
        return matchRepository.findPaginated(page, size);
    }

    public List<Match> getMatches(int page, int size, String playerName) {
        if (playerName != null && !playerName.isBlank()) {
            return matchRepository.findByPlayerName(playerName);
        }

        return matchRepository.findPaginated(page, size);
    }
}
