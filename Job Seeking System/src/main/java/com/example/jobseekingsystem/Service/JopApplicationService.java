package com.example.jobseekingsystem.Service;


import com.example.jobseekingsystem.Model.JopApplication;
import com.example.jobseekingsystem.Repository.JopApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JopApplicationService {
    private final JopApplicationRepository jopApplicationRepository;

    public List<JopApplication> getJopApplications() {
        return jopApplicationRepository.findAll();
    }
    public void applyForJopApplication(JopApplication jopApplication) {
        jopApplicationRepository.save(jopApplication);
    }
    public Boolean withdrawJopApplication(Integer id) {
        JopApplication oldJopApplication =jopApplicationRepository.getById(id);
        if (oldJopApplication==null) {
            return false;
        }
        jopApplicationRepository.delete(oldJopApplication);
        return true;
    }


}
