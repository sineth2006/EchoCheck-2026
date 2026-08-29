package lk.ijse.cmjd114_115.EcoCheck2026.Serive.secure;

import lk.ijse.cmjd114_115.EcoCheck2026.dto.UserDTO;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.secure.JWTResponse;
import lk.ijse.cmjd114_115.EcoCheck2026.dto.secure.SignIn;

public interface AuthService {
        JWTResponse signIn(SignIn signIn);
        JWTResponse signUp(UserDTO user);

}
