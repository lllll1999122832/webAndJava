package org.example.sass.controller;

import org.example.sass.pojo.base.ResponseResultVO;
import org.example.sass.service.UserService;
import org.example.sass.vo.LoginRequestVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author Baolai.Lin
 * @version 1.0
 * @date 2025/5/7
 */
@RestController
@RequestMapping ("/user")
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping("/login")
    public ResponseResultVO login(@RequestBody LoginRequestVO loginRequestVO) {
        return userService.login(loginRequestVO);
    }

    @PostMapping("/logout")
    public ResponseResultVO logout(@RequestBody LoginRequestVO loginRequestVO) {
        return userService.logout(loginRequestVO);
    }


    @GetMapping("/info")
    public ResponseResultVO info(@RequestParam String token) {
        return userService.info(token);
    }

    @GetMapping("/menu")
    public ResponseResultVO getMenu() {
        return userService.getMenu();
    }

}
