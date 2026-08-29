package lk.ijse.cmjd114_115.EcoCheck2026.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "climate_actions")
@Builder
public class ClimateActionEntity implements Serializable {

    @Id
    @Column(name = "climate_action_id") // CRITICAL FIX: Maps Java camelCase property to snake_case column
    private String climateActionId;

    private String title;
    private String description;

    @Column(name = "estimated_co2_reduction")
    private String estimatedCO2Reduction;

    private String points;

    @ManyToOne
    @JoinColumn(name = "action_category_id")
    private ActionCategoryEntity actionCategory;

    @JsonIgnore
    @OneToMany(mappedBy = "climateAction")
    private List<UserActionEntity> userActions;
}
