package com.admin.controller;

import com.admin.dto.AuthRequest;
import com.admin.dto.AuthResponse;
import com.admin.dto.CustomUserDetails;
import com.admin.entity.Menu;
import com.admin.entity.RefreshToken;
import com.admin.entity.User;
import com.admin.repository.ListMenu;
import com.admin.service.JwtService;
import com.admin.service.MenuService;
import com.admin.service.RefreshTokenService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {


    private final AuthenticationManager authenticationManager;


    private final JwtService jwtService;


    private final RefreshTokenService refreshTokenService;

    private final MenuService menuService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        CustomUserDetails user = (CustomUserDetails) userDetails;
        String token = jwtService.generateToken(userDetails);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getUser().getEmail());
        List<ListMenu> allMenuNames = menuService.getAllMenuNames(((CustomUserDetails) userDetails).getUser().getId());

        return ResponseEntity.ok(new AuthResponse(token, refreshToken.getToken(), allMenuNames));
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody Map<String, String> request) {

        String requestToken = request.get("refreshToken");

        RefreshToken refreshToken = refreshTokenService.verifyToken(requestToken);

        User user = refreshToken.getUser();

        UserDetails userDetails = new CustomUserDetails(user);

        String newAccessToken = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(
                Map.of("accessToken", newAccessToken)
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody Map<String, String> request) {
        String token = request.get("refreshToken");
        RefreshToken logout = refreshTokenService.logout(token);
        return ResponseEntity.ok("Logged out");
    }

    @GetMapping("/test")
    public String test(){
        return "test";
    }
}
