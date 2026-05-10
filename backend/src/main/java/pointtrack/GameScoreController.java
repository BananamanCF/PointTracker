package pointtrack;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000/")
@RequestMapping("/api/score")
@RestController
public class GameScoreController {

    private final GameScoreService gameScoreService;

    public GameScoreController(GameScoreService gameScoreService) {
        this.gameScoreService = gameScoreService;
    }

    @GetMapping
    public GameScore getScore() {
        return gameScoreService.getScore();
    }

    @PostMapping("/corbin/increment")
    public GameScore incrementCorbin() {
        return gameScoreService.incrementCorbin();
    }

    @PostMapping("/weiyiyi/increment")
    public GameScore incrementWeiyiyi() {
        return gameScoreService.incrementWeiyiyi();
    }

    @PostMapping("/corbin/decrement")
    public GameScore decrementCorbin() {
        return gameScoreService.decrementCorbin();
    }

    @PostMapping("/weiyiyi/decrement")
    public GameScore decrementWeiyiyi() {
        return gameScoreService.decrementWeiyiyi();
    }

    @PostMapping("/reset")
    public GameScore resetScore() {
        return gameScoreService.resetScore();
    }

    @GetMapping("/test")
    public String test() {
        return "Backend is working";
    }
}