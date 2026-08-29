package lk.ijse.cmjd114_115.EcoCheck2026.Serive.impl;

import lk.ijse.cmjd114_115.EcoCheck2026.Serive.GoalService;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.GoalDTO;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GoalIMPL implements GoalService {
    @Override
    public void savegoal(GoalDTO goal) {

    }

    @Override
    public GoalDTO getselectecgoal(String goalId) {
        return null;
    }

    @Override
    public List<GoalDTO> getallgoals() {
        return List.of();
    }

    @Override
    public void updategoal(String goalId, GoalDTO goal) {

    }

    @Override
    public void deletegoal(String goalId) {

    }
}
