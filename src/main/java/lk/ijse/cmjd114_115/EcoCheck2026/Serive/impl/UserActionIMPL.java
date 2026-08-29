package lk.ijse.cmjd114_115.EcoCheck2026.Serive.impl;

import jakarta.transaction.Transactional;
import lk.ijse.cmjd114_115.EcoCheck2026.Exception.DataNotFoundException;
import lk.ijse.cmjd114_115.EcoCheck2026.Serive.UserActionService;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.Conversion;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.IdGenerate;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.ClimateActionDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.UserActionDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.UserDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.UserActionDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.UserDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.enums.Role;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.ClimateActionEntity;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.UserActionEntity;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class UserActionIMPL implements UserActionService {
    private final UserActionDao userActionDao;
    private final Conversion conversion;
    private final UserDao userDao;
    private final ClimateActionDao climateActionDao;

    @Override
    public void saveuserAction(UserActionDTO userAction) {//DONE

        userDao.findById(userAction.getUserUseId())
                .orElseThrow(() -> new DataNotFoundException("User Not Found"));
        climateActionDao.findById(userAction.getClimateActionClimateActionId())
                .orElseThrow(() -> new DataNotFoundException("Climate Action Not Found"));
        userAction.setUserActionId(IdGenerate.userActionId());
        userActionDao.save(conversion.toUserActionEntity(userAction));
    }

    @Override
    public UserActionDTO getselecteduserAction(String userActionid) {//DONE
        UserActionEntity useractionEntity = userActionDao.findById(userActionid)
                .orElseThrow(() -> new DataNotFoundException("UserAction not found!"));
        return conversion.toUserActionDTO(useractionEntity);
    }

    @Override
    public List<UserActionDTO> getalluserActions() {//DONE
        return conversion.toUserActionDTOList(userActionDao.findAll());
    }

    @Override
    public void updateuserAction(String userActionid, UserActionDTO userAction) {//DONE

        UserEntity foundUserEntity = userDao.findById(userAction.getUserUseId())
                .orElseThrow(() -> new DataNotFoundException("User Not Found"));
        ClimateActionEntity foundClimateActionEntity = climateActionDao.findById(userAction.getClimateActionClimateActionId())
                .orElseThrow(() -> new DataNotFoundException("Climate Action Not Found"));
        UserActionEntity foundUserActionEntity = userActionDao.findById(userActionid)
                .orElseThrow(() -> new DataNotFoundException("User Action Not Found"));

        foundUserActionEntity.setClimateAction(foundClimateActionEntity);
        foundUserActionEntity.setUser(foundUserEntity);
        foundUserActionEntity.setQuantity(userAction.getQuantity());
        foundUserActionEntity.setTotalReduction(userAction.getTotalReduction());
        foundUserActionEntity.setCompletedDate(userAction.getCompletedDate());
    }

    @Override
    public void deleteuserAction(String userActionid) {//DONE
        userActionDao.findById(userActionid)
                .orElseThrow(() -> new DataNotFoundException("User Action Not Found"));
        userActionDao.deleteById(userActionid);
    }
}
