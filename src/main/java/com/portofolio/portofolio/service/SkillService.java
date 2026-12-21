
package com.portofolio.portofolio.service;

import com.portofolio.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillService {

    public List<Skill> getAllSkills() {
        List<Skill> skills = new ArrayList<>();

        // A. Design Skills - Menengah
        skills.add(new Skill("UI/UX Design", "Menengah", "Design Skills"));
        skills.add(new Skill("Prototyping menggunakan Figma", "Menengah", "Design Skills"));
        skills.add(new Skill("Dashboard Design", "Menengah", "Design Skills"));
        skills.add(new Skill("Pemahaman dasar psikologi warna", "Menengah", "Design Skills"));

        // B. Technical Skills - Dasar
        skills.add(new Skill("Dasar pemrograman Java", "Dasar", "Technical Skills"));
        skills.add(new Skill("Dasar database", "Dasar", "Technical Skills"));
        skills.add(new Skill("Analisis dan perancangan sistem informasi", "Dasar", "Technical Skills"));
        skills.add(new Skill("Dasar konfigurasi jaringan komputer", "Dasar", "Technical Skills"));
        skills.add(new Skill("Microsoft Word dan Excel", "Dasar", "Technical Skills"));

        // C. Soft Skills - Baik
        skills.add(new Skill("Teamwork", "Baik", "Soft Skills"));
        skills.add(new Skill("Communication", "Baik", "Soft Skills"));
        skills.add(new Skill("Creative Thinking", "Baik", "Soft Skills"));
        skills.add(new Skill("Problem Solving", "Baik", "Soft Skills"));
        skills.add(new Skill("Event Planning", "Baik", "Soft Skills"));

        return skills;
    }
}
