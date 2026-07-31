package org.shivam.script_writer.controller;

import org.shivam.script_writer.dto.ScriptRequest;
import org.shivam.script_writer.dto.ScriptResponse;
import org.shivam.script_writer.entity.User;
import org.shivam.script_writer.service.ScriptService;
import org.shivam.script_writer.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/script")
public class ScriptController {

    private final UserService userService;
    private final ScriptService scriptService;

    public ScriptController(UserService userService, ScriptService scriptService) {
        this.userService = userService;
        this.scriptService = scriptService;
    }
    @PostMapping()
    public ResponseEntity<ScriptResponse> createScript(@RequestBody ScriptRequest scriptRequest, @AuthenticationPrincipal Jwt jwt){
        User user = userService.getCurrentUser(jwt);
        ScriptResponse scriptResponse =scriptService.createScript(scriptRequest,user);
        return ResponseEntity.ok(scriptResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScriptResponse> getScript(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt){
        User user = userService.getCurrentUser(jwt);
        ScriptResponse scriptResponse =scriptService.getScript(id,user);
        return ResponseEntity.ok(scriptResponse);
    }

    @GetMapping()
    public ResponseEntity<List<ScriptResponse>> getScriptsForUser(@AuthenticationPrincipal Jwt jwt){
        User user = userService.getCurrentUser(jwt);
        List<ScriptResponse>  userScriptResponses=scriptService.getScriptsForUser(user);
        return ResponseEntity.ok(userScriptResponses);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScript(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        User user = userService.getCurrentUser(jwt);
        scriptService.deleteScript(id, user);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteScripts(@RequestBody List<Long> ids, @AuthenticationPrincipal Jwt jwt) {
        User user = userService.getCurrentUser(jwt);
        scriptService.deleteScripts(ids, user);
        return ResponseEntity.noContent().build();
    }










}



















