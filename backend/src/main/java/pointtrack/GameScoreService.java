package pointtrack;

import pointtrack.GameScore;
import pointtrack.GameScoreRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class GameScoreService {

    private final GameScoreRepository gameScoreRepository;

    public GameScoreService(GameScoreRepository gameScoreRepository) {
        this.gameScoreRepository = gameScoreRepository;
    }

    public GameScore getScore() {
        return gameScoreRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Game score not found"));
    }

    public GameScore incrementCorbin() {
        GameScore score = getScore();
        score.setCorbin(score.getCorbin() + 1);
        score.setUpdatedAt(OffsetDateTime.now());
        return gameScoreRepository.save(score);
    }

    public GameScore incrementWeiyiyi() {
        GameScore score = getScore();
        score.setWeiyiyi(score.getWeiyiyi() + 1);
        score.setUpdatedAt(OffsetDateTime.now());
        return gameScoreRepository.save(score);
    }

    public GameScore decrementCorbin() {
        GameScore score = getScore();
        score.setCorbin(score.getCorbin() - 1);
        score.setUpdatedAt(OffsetDateTime.now());
        return gameScoreRepository.save(score);
    }

    public GameScore decrementWeiyiyi() {
        GameScore score = getScore();
        score.setWeiyiyi(score.getWeiyiyi() - 1);
        score.setUpdatedAt(OffsetDateTime.now());
        return gameScoreRepository.save(score);
    }

    public GameScore resetScore() {
        GameScore score = getScore();
        score.setCorbin(0);
        score.setWeiyiyi(0);
        score.setUpdatedAt(OffsetDateTime.now());
        return gameScoreRepository.save(score);
    }
}