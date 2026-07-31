package org.shivam.script_writer.service;

import jakarta.persistence.EntityNotFoundException;
import org.shivam.script_writer.dto.ScriptRequest;
import org.shivam.script_writer.dto.ScriptResponse;
import org.shivam.script_writer.entity.Script;
import org.shivam.script_writer.entity.ScriptCategory;
import org.shivam.script_writer.entity.User;
import org.shivam.script_writer.repo.ScriptCategoryRepository;
import org.shivam.script_writer.repo.ScriptRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScriptService {

    private final ScriptRepository scriptRepository;
    private final ScriptCategoryRepository scriptCategoryRepository;



    public ScriptService(ScriptRepository scriptRepository, ScriptCategoryRepository scriptCategoryRepository) {
        this.scriptRepository = scriptRepository;
        this.scriptCategoryRepository = scriptCategoryRepository;
    }


    public ScriptResponse createScript(ScriptRequest scriptRequest, User user) {

        ScriptCategory scriptCategory =  scriptCategoryRepository.findById(scriptRequest.categoryId()).orElseThrow(()->new RuntimeException("Not found category"));

        Script newScript = new Script(
                scriptRequest.title(),
                scriptRequest.description(),
                scriptRequest.videoShootDay(),
                user,
                scriptCategory
        );

        Script savedScript =  scriptRepository.save(newScript);

        return new ScriptResponse(
                savedScript.getId(),
                savedScript.getTitle(),
                savedScript.getDescription(),
                savedScript.getCreatedAt(),
                savedScript.getVideoShootDay(),
                savedScript.getCategory().getId(),
                savedScript.getCategory().getName(),
                savedScript.getUser().getId()
        );

    }

    public ScriptResponse getScript(Long scriptId,User currentUser){
       Script getScript =  scriptRepository.findById(scriptId).orElseThrow(() -> new RuntimeException("script not found"));

        if (!getScript.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("You do not have permission to view this script");
        }

        return new ScriptResponse(
                getScript.getId(),
                getScript.getTitle(),
                getScript.getDescription(),
                getScript.getCreatedAt(),
                getScript.getVideoShootDay(),
                getScript.getCategory().getId(),
                getScript.getCategory().getName(),
                getScript.getUser().getId()
        );

    }

    public List<ScriptResponse> getScriptsForUser(User currentUser) {
        List<Script> scripts = scriptRepository.findByUser(currentUser);

        return scripts.stream()
                .map(script -> new ScriptResponse(
                        script.getId(),
                        script.getTitle(),
                        script.getDescription(),
                        script.getCreatedAt(),
                        script.getVideoShootDay(),
                        script.getCategory().getId(),
                        script.getCategory().getName(),
                        script.getUser().getId()
                ))
                .collect(Collectors.toList());
    }

    public void deleteScript(Long scriptId, User currentUser) {
        Script script = scriptRepository.findById(scriptId)
                .orElseThrow(() -> new EntityNotFoundException("Script not found"));

        if (!script.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("You do not have permission to delete this script");
        }

        scriptRepository.delete(script);
    }


    public void deleteScripts(List<Long> scriptIds, User currentUser) {
        List<Script> scripts = scriptRepository.findAllById(scriptIds);

        // Check: did we find all requested IDs?
        if (scripts.size() != scriptIds.size()) {
            throw new EntityNotFoundException("One or more scripts not found");
        }

        // Check: does the current user own every one of them?
        boolean allOwnedByUser = scripts.stream()
                .allMatch(script -> script.getUser().getId().equals(currentUser.getId()));

        if (!allOwnedByUser) {
            throw new AccessDeniedException("You do not have permission to delete one or more of these scripts");
        }

        scriptRepository.deleteAll(scripts);
    }









}
