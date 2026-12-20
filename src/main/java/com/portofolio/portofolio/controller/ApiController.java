
package com.portofolio.portofolio.controller;

import com.portofolio.portofolio.model.ContactMessage;
import com.portofolio.portofolio.model.Project;
import com.portofolio.portofolio.service.ContactService;
import com.portofolio.portofolio.service.ProfileService;
import com.portofolio.portofolio.service.ProjectService;
import com.portofolio.portofolio.service.SkillService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final ProfileService profileService;
    private final SkillService skillService;
    private final ProjectService projectService;
    private final ContactService contactService;

    public ApiController(
            ProfileService profileService,
            SkillService skillService,
            ProjectService projectService,
            ContactService contactService) {

        this.profileService = profileService;
        this.skillService = skillService;
        this.projectService = projectService;
        this.contactService = contactService;
    }

    @GetMapping("/profile")
    public Object getProfile() {
        return profileService.getProfile();
    }

    @GetMapping("/skills")
    public Object getSkills() {
        return skillService.getAllSkills();
    }

    @GetMapping("/projects")
    public List<Project> getProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> getProject(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);

        if (project == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(project);
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> addProject(
            @RequestBody Project project) {

        if (project.getJudul() == null || project.getJudul().isBlank()
                || project.getDeskripsi() == null || project.getDeskripsi().isBlank()
                || project.getTeknologi() == null || project.getTeknologi().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        Project savedProject = projectService.addProject(project);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedProject);
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long id,
            @RequestBody Project project) {

        if (project.getJudul() == null || project.getJudul().isBlank()
                || project.getDeskripsi() == null || project.getDeskripsi().isBlank()
                || project.getTeknologi() == null || project.getTeknologi().isBlank()) {

            return ResponseEntity.badRequest().build();
        }

        Project updatedProject =
                projectService.updateProject(id, project);

        if (updatedProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProject);
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {

        boolean deleted = projectService.deleteProject(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/contact")
    public ResponseEntity<?> sendMessage(
            @Valid @RequestBody ContactMessage message) {

        contactService.saveMessage(message);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Pesan berhasil dikirim.");
    }
}
