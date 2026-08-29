package lk.ijse.cmjd114_115.EcoCheck2026.Serive.impl;

import jakarta.transaction.Transactional;
import lk.ijse.cmjd114_115.EcoCheck2026.Exception.DataNotFoundException;
import lk.ijse.cmjd114_115.EcoCheck2026.Serive.CategoryService;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.Conversion;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.IdGenerate;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.ActionCategoryDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.UserDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.ActionCategoryDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.UserDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.enums.Role;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.ActionCategoryEntity;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Transactional
@RequiredArgsConstructor
@Service//this shoud use when you write final private final method in actioncategorycontroller
public class ActionCategoryIMPL implements CategoryService {
    private final ActionCategoryDao actionCategoryDao;
    private final Conversion conversion;


    @Override
    public void saveaction(ActionCategoryDTO category) {
        //    -----Generate User Id
        category.setCategoryId(IdGenerate.actionCategoryId());
//        -----Save the data
        ActionCategoryEntity actionCategoryEntity = conversion.toactionCategoryEntity(category);
        actionCategoryDao.save(actionCategoryEntity);
    }

    @Override
    public ActionCategoryDTO getselecteduser(String categoryid) {
        ActionCategoryEntity actionCategoryEntity = actionCategoryDao.findById(categoryid)
                .orElseThrow(() -> new DataNotFoundException("category not found!"));
        return conversion.toactionCategoryDTO(actionCategoryEntity);
    }

    @Override
    public List<ActionCategoryDTO> getallusers() {
        return conversion.toactionCategoryDTOList(actionCategoryDao.findAll());
    }

    @Override
    public void updatecategory(String actionCategoryId, ActionCategoryDTO actionCategory) {
        ActionCategoryEntity foundCategory = actionCategoryDao.findById(actionCategoryId)
                .orElseThrow(() -> new RuntimeException("category not found!"));
        foundCategory.setDescription(actionCategory.getDescription());
        foundCategory.setName(actionCategory.getName());

    }

    @Override
    public void deleteuser(String categoryid) {
        ActionCategoryEntity foundactionCategory = actionCategoryDao.findById(categoryid)
                .orElseThrow(() -> new DataNotFoundException("category not found!"));
        actionCategoryDao.delete(foundactionCategory);
    }
}
