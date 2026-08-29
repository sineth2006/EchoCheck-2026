package lk.ijse.cmjd114_115.EcoCheck2026.Serive.impl;

import jakarta.transaction.Transactional;
import lk.ijse.cmjd114_115.EcoCheck2026.Exception.DataNotFoundException;
import lk.ijse.cmjd114_115.EcoCheck2026.Serive.ClimateService;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.Conversion;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.IdGenerate;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.ActionCategoryDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.ClimateActionDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.UserActionDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.ClimateActionDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.UserDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.enums.Role;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.ClimateActionEntity;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.UserActionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class ClimateActionIMPL implements ClimateService {
    private final ClimateActionDao climateactionDao;
    private final ActionCategoryDao actionCategoryDao;
    private final Conversion conversion;

    @Override
    public void saveclimate(ClimateActionDTO climate) {
        actionCategoryDao.findById(climate.getActionCategoryId())
                .orElseThrow(() -> new DataNotFoundException("ActionCategory not found"));
        climate.setClimateActionId(IdGenerate.climateActionId());
        climateactionDao.save(conversion.toclimateActionEntity(climate));


    }

    @Override
    public ClimateActionDTO getselecteclimate(String climateid) {
   return null;
    }

    @Override
    public List<ClimateActionDTO> getallclimates() {

          return null;
    }

    @Override
    public void updateclimate(String climateid, ClimateActionDTO climate) {
        System.out.println("Updated climate id is " + climateid +" and the climate is: " + climate.toString());
    }

    @Override
    public void deleteclimate(String climateid) {
        System.out.println("To be updated the climate id " + climateid +" as: " + climateid.toString());
    }
}
