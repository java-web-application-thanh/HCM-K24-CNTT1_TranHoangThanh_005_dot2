package com.rikkie.hcmk24cntt1_tranhoangthanh_005.controller;

import com.rikkie.hcmk24cntt1_tranhoangthanh_005.model.Student;
import com.rikkie.hcmk24cntt1_tranhoangthanh_005.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @GetMapping
    public String list(Model model,
                       @RequestParam(name = "keyword", required = false) String keyword){

        List<Student> students = repo.findAll();

        if (keyword != null && !keyword.isEmpty()) {
            students = students.stream()
                    .filter(s -> s.getFullName().toLowerCase().contains(keyword.toLowerCase())
                            || s.getStudentCode().toLowerCase().contains(keyword.toLowerCase()))
                    .toList();
        }

        model.addAttribute("students", students);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Student s, Model model) {

        Map<String, String> errors = new HashMap<>();

        if (s.getFullName() == null || s.getFullName().length() < 5) {
            errors.put("fullName", "Tên >=5 ký tự");
        } else if (s.getFullName().matches(".*\\d.*")) {
            errors.put("fullName", "Không chứa số");
        }

        if (repo.isDuplicateCode(s.getStudentCode())) {
            errors.put("studentCode", "Mã trùng");
        }

        if (s.getBirthDate() != null) {
            int age = Period.between(s.getBirthDate(), LocalDate.now()).getYears();
            if (age < 6 || age > 25) {
                errors.put("birthDate", "Tuổi 6-25");
            }
        }

        if (s.getAverageScore() == null ||
                s.getAverageScore() < 0 || s.getAverageScore() > 10) {
            errors.put("averageScore", "0-10");
        }

        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("student", s);
            return "form";
        }

        repo.save(s);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", repo.findByid(id));
        return "form";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute Student s) {
        repo.update(s);
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.delete(id);
        return "redirect:/students";
    }
}

