package com.rikkie.hcmk24cntt1_tranhoangthanh_005.repository;

import com.rikkie.hcmk24cntt1_tranhoangthanh_005.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private List<Student> list = new ArrayList<>();
    private Long currentId = 1L;

    public List<Student> findAll() {
        return list;
    }

    public void save(Student s){
        s.setId(currentId++);
        list.add(s);
    }

    public void update(Student s){
        for (int i = 0; i < list.size(); i++){
            if (list.get(i).getId().equals(s.getId())){
                list.set(i,s);
                break;
            }
        }
    }

    public void delete(Long id){
        list.removeIf(s -> s.getId().equals(id));
    }

    public Student findByid (Long id){
        return list.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst().orElse(null);
    }

    public boolean isDuplicateCode(String code){
        return list.stream()
                .anyMatch(s -> s.getStudentCode().equalsIgnoreCase(code));
    }
}
