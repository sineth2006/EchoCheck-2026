package lk.ijse.cmjd114_115.EcoCheck2026.Serive.impl;

import jakarta.transaction.Transactional;
import lk.ijse.cmjd114_115.EcoCheck2026.Exception.DataNotFoundException;
import lk.ijse.cmjd114_115.EcoCheck2026.Serive.UserService;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.Conversion;
import lk.ijse.cmjd114_115.EcoCheck2026.Utill.IdGenerate;
import lk.ijse.cmjd114_115.EcoCheck2026.dao.UserDao;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.UserDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.enums.Role;
import lk.ijse.cmjd114_115.EcoCheck2026.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class UserSeriveIMPL implements UserService {
    private final UserDao userDao;
    private final Conversion conversion;

    @Override
    public void saveuser(UserDTO user) {//DONE
    //    -----Generate User Id
        user.setUseId(IdGenerate.userId());
//        -----Save the data
       UserEntity userEntity = conversion.toUserEntity(user);
      userDao.save(userEntity);

    }

    @Override
    public UserDTO getselecteduser(String userId) {//DONE
        UserEntity userEntity = userDao.findById(userId)
                .orElseThrow(() -> new DataNotFoundException("User not found!"));
        return conversion.toUserDTO(userEntity);

    }

    @Override
    public List<UserDTO> getallusers() {//done
        UserDetails currentUser = (UserDetails) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();


        boolean isAdmin = currentUser.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN")
                        || auth.getAuthority().equals("ADMIN"));

        if (isAdmin) {

            return conversion.toUserDTOList(userDao.findAll());
        } else {

            return conversion.toUserDTOList(userDao.findByRole(Role.USER));
        }
    }

    @Override
    public void updateuser(String userId, UserDTO user) {//DONE
        UserEntity foundUser = userDao.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        foundUser.setFirstName(user.getFirstName());
        foundUser.setLastName(user.getLastName());
        foundUser.setEmail(user.getEmail());
        foundUser.setPassword(user.getPassword());
        foundUser.setRole(user.getRole());

    }

    @Override
    public void deleteuser(String userId) {
        UserEntity foundUser = userDao.findById(userId)
                .orElseThrow(() -> new DataNotFoundException("User not found!"));
        userDao.delete(foundUser);
    }

}
