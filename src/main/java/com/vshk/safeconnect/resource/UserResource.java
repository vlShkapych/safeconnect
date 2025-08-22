package com.vshk.safeconnect.resource;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vshk.safeconnect.domain.Response;
import com.vshk.safeconnect.dtorequset.UserRequest;
import com.vshk.safeconnect.entity.UserEntity;
import com.vshk.safeconnect.service.UserService;
import com.vshk.safeconnect.service.impl.UserServiceImpl;
import com.vshk.safeconnect.utils.RequestUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.OK;
import static java.util.Collections.emptyMap;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = {"/user"})
public class UserResource {

    private final UserServiceImpl userService;

    @PostMapping("/register")
    public ResponseEntity<Response> saveUser(@RequestBody @Valid UserRequest user, HttpServletRequest request) {
        userService.createUser(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword());
        return ResponseEntity.created(getUri()).body(RequestUtils.getResponse(request,emptyMap(),"Account created. Check your email to enable your account",CREATED));
    }
   

    private URI getUri(){
        return URI.create("null");
    }
    
    @GetMapping("/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response> getUsers(HttpServletRequest request) {
        var u = userService.getAllUsers();
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(RequestUtils.getResponse(request, Map.of("users",u),"Users retrieved successfully",OK));
}


}
