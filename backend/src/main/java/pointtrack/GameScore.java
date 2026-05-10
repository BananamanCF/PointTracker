package pointtrack;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "game_score")
public class GameScore {

    @Id
    private Long id;

    @Column(name = "Corbin", nullable = false)
    private Integer corbin;

    @Column(name = "Weiyiyi", nullable = false)
    private Integer weiyiyi;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    public GameScore() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCorbin() {
        return corbin;
    }

    public void setCorbin(Integer corbin) {
        this.corbin = corbin;
    }

    public Integer getWeiyiyi() {
        return weiyiyi;
    }

    public void setWeiyiyi(Integer weiyiyi) {
        this.weiyiyi = weiyiyi;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}