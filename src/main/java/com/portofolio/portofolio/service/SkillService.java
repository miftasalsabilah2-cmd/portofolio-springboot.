
package com.portofolio.portofolio.service;

import com.portofolio.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillService {

    public List<Skill> getAllSkills() {
        List<Skill> skills = new ArrayList<>();

        skills.add(new Skill("Java", "Menengah"));
        skills.add(new Skill("HTML", "Menengah"));
        skills.add(new Skill("CSS", "Menengah"));
        skills.add(new Skill("Spring Boot", "Dasar"));
        skills.add(new Skill("Microsoft Office", "Menengah"));

        return skills;
    }
}
