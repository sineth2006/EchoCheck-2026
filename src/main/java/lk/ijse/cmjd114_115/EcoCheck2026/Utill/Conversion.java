package lk.ijse.cmjd114_115.EcoCheck2026.Utill;

import lk.ijse.cmjd114_115.EcoCheck2026.dto.*;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Conversion {
    private final ModelMapper mapper;

    //--------------User-Conversion--------------
    public UserDTO toUserDTO(UserEntity entity) {

        UserDTO dto = mapper.map(entity, UserDTO.class);

        dto.setUseId(entity.getUserId());

        return dto;
    }

    public UserEntity toUserEntity(UserDTO userDTO) {

        UserEntity entity = mapper.map(userDTO, UserEntity.class);

        entity.setUserId(userDTO.getUseId());

        return entity;
    }

    public List<UserDTO> toUserDTOList(List<UserEntity> entities) {

        return entities.stream()
                .map(this::toUserDTO)
                .toList();
    }
    // --------------UserAction-Conversion--------------
    public UserActionDTO toUserActionDTO(UserActionEntity userActionEntity) {
        return mapper.map(userActionEntity, UserActionDTO.class);
    }

    public UserActionEntity toUserActionEntity(UserActionDTO userActionDTO) {
        return mapper.map(userActionDTO, UserActionEntity.class);
    }

    public List<UserActionDTO> toUserActionDTOList(List<UserActionEntity> userActionEntities) {
        return mapper.map(userActionEntities,
                new TypeToken<List<UserActionDTO>>() {}.getType()
        );
    }



    //--------------climate-action-Conversion--------------
    public ClimateActionDTO toclimateActionDTO(ClimateActionEntity climateActionEntity) {
        return mapper.map(climateActionEntity, ClimateActionDTO.class);
    }

    public ClimateActionEntity toclimateActionEntity(ClimateActionDTO climateActionDTO) {
        return mapper.map(climateActionDTO, ClimateActionEntity.class);
    }

    public List<ClimateActionDTO> toclimateActionDTOList(List<ClimateActionEntity> climateActionEntityList) {
        return mapper.map(climateActionEntityList,
                new TypeToken<List<ClimateActionDTO>>() {
                }.getType()
        );
    }


    //--------------ActionCategory-Conversion--------------
    public ActionCategoryDTO toactionCategoryDTO(ActionCategoryEntity actionCategoryEntity) {
        return mapper.map(actionCategoryEntity, ActionCategoryDTO.class);
    }

    public ActionCategoryEntity toactionCategoryEntity(ActionCategoryDTO actionCategoryDTO) {
        return mapper.map(actionCategoryDTO, ActionCategoryEntity.class);
    }

    public List<ActionCategoryDTO> toactionCategoryDTOList(List<ActionCategoryEntity> actionCategoryEntityList) {
        return mapper.map(actionCategoryEntityList,
                new TypeToken<List<ActionCategoryDTO>>() {
                }.getType()
        );
    }
    // --------------Goal-Conversion--------------
//    public GoalEntity toGoalEntity(GoalDTO goalDTO) {
//        if (goalDTO == null) {
//            return null;
//        }
//
//        // 1. BYPASS MODELMAPPER: Manually instantiate and map plain data fields
//        GoalEntity entity = new GoalEntity();
//        entity.setId(goalDTO.getId());
//        entity.setTitle(goalDTO.getTitle());
//        entity.setTargetReduction(goalDTO.getTargetReduction());
//        entity.setTargetDate(goalDTO.getTargetDate());
//        entity.setStatus(goalDTO.getStatus());
//
//        // 2. CRITICAL MANUALLY FIXED LINK: Explicitly build and assign the user relationship stub
//        if (goalDTO.getUserId() != null) {
//            UserEntity userStub = new UserEntity();
//
//            // This explicitly links your DTO's "userId" string to your UserEntity property "useId"
//            userStub.setUseId(goalDTO.getUserId());
//
//            // Attach the placeholder block directly to the entity
//            entity.setUser(userStub);
//        }
//
//        return entity;
//    }

}
