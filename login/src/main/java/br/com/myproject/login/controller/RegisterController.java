package br.com.myproject.login.controller;


import br.com.myproject.login.model.AuthUser;
import br.com.myproject.login.model.DataRegister;
import br.com.myproject.login.model.UserProfile;
import br.com.myproject.login.repository.AuthUserRepository;
import br.com.myproject.login.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("register")
public class RegisterController {
    @Autowired
    private AuthUserRepository repository;

    @Autowired
    private UserProfileRepository userProfileRepository;

    @PostMapping
    public ResponseEntity register(@RequestBody DataRegister data) {
        var user = new AuthUser(data);
        repository.save(user);
        var userProfile = new UserProfile(data);
        userProfile.setAuthUser(user);
        userProfileRepository.save(userProfile);
        return ResponseEntity.ok().build();
    }
}
