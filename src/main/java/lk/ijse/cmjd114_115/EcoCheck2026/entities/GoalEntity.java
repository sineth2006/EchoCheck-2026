package lk.ijse.cmjd114_115.EcoCheck2026.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.enums.GoalStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "goals") // Ensure this name is completely lowercase
public class GoalEntity {

    @Id
    private String id;
    private String title;
    private String targetReduction;
    private String targetDate;
    @Enumerated(EnumType.STRING)
    private GoalStatus status;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "user_id") // Maps perfectly to user_table.use_id
    private UserEntity user;
}
