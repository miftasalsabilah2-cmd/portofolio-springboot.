
package com.portofolio.portofolio.controller;

import com.portofolio.portofolio.service.ProfileService;
import com.portofolio.portofolio.service.SkillService;
import com.portofolio.portofolio.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final ProfileService profileService;
    private final SkillService skillService;
    private final ProjectService projectService;

    public PageController(
            ProfileService profileService,
            SkillService skillService,
            ProjectService projectService) {

        this.profileService = profileService;
        this.skillService = skillService;
        this.projectService = projectService;
    }

    @GetMapping({
        "/",
        "/pendidikan",
        "/keahlian",
        "/projects",
        "/organisasi",
        "/kontak"
    })
    public String home(Model model) {

        model.addAttribute("profile",
                profileService.getProfile());

        model.addAttribute("skills",
                skillService.getAllSkills());

        model.addAttribute("projects",
                projectService.getAllProjects());

        return "index";
    }
}
