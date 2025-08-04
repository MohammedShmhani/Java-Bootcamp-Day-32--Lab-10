package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Repository.JopPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService{
    private final JopPostRepository jopPostRepository;

    public List<JobPost> getJobPosts(){
        return jopPostRepository.findAll();
    }
    public void addJobPost(JobPost jobPost){
        jopPostRepository.save(jobPost);
    }
    public Boolean updateJobPost(Integer id,JobPost jobPost){
        JobPost oldjobPost = jopPostRepository.getById(id);
        if (oldjobPost==null){
            return false;
        }
        oldjobPost.setTitle(jobPost.getTitle());
        oldjobPost.setDescription(jobPost.getDescription());
        oldjobPost.setSalary(jobPost.getSalary());
        oldjobPost.setLocation(jobPost.getLocation());
        oldjobPost.setPostingDate(jobPost.getPostingDate());
        jopPostRepository.save(oldjobPost);
        return true;
    }
    public Boolean deleteJobPost(Integer id){
        JobPost oldjobPost = jopPostRepository.getById(id);
        if (oldjobPost==null){
            return false;
        }
        jopPostRepository.delete(oldjobPost);
        return true;
    }
}
