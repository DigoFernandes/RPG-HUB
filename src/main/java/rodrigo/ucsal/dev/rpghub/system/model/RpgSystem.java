package rodrigo.ucsal.dev.rpghub.system.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor(access =  AccessLevel.PROTECTED)
@AllArgsConstructor(access =  AccessLevel.PRIVATE)
@Builder

@Entity
@Table(name = "systems")
public class RpgSystem {
    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 300)
    private String description;

    @Column(name ="created_at" ,nullable = false, updatable = false, insertable = false)
    private OffsetDateTime creationAt;

    @Column(name ="updated_at" ,nullable = false, updatable = false, insertable = false)
    private OffsetDateTime updatedAt;
}
