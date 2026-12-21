
package com.portofolio.portofolio.service;

import com.portofolio.portofolio.model.Project;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectService {

    private final List<Project> projects = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(0);

    public ProjectService() {
        addProject(new Project(null,
                "Website Portofolio Pribadi",
                "Website untuk menampilkan profil, pendidikan, keahlian, organisasi, dan proyek pribadi.",
                "Java, Spring Boot, HTML, CSS"));

        addProject(new Project(null,
                "Panen Terbuka",
                "Desain UI/UX untuk sistem pencatatan dan monitoring hasil panen kelapa sawit.",
                "Figma, UI/UX Design, Prototyping"));

        addProject(new Project(null,
                "Sistem Informasi Manajemen Seragam (SIMASERA)",
                "Sistem informasi untuk mengelola data, stok, dan pengambilan seragam mahasiswa.",
                "PHP, HTML, CSS, UI/UX Design"));
    }

    public List<Project> getAllProjects() {
        return projects;
    }

    public Project getProjectById(Long id) {
        return projects.stream()
                .filter(project -> project.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Project addProject(Project project) {
        project.setId(counter.incrementAndGet());
        projects.add(project);
        return project;
    }

    public Project updateProject(Long id, Project updatedProject) {
        Project existingProject = getProjectById(id);

        if (existingProject == null) {
            return null;
        }

        existingProject.setJudul(updatedProject.getJudul());
        existingProject.setDeskripsi(updatedProject.getDeskripsi());
        existingProject.setTeknologi(updatedProject.getTeknologi());

        return existingProject;
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(
                project -> project.getId().equals(id)
        );
    }
}
