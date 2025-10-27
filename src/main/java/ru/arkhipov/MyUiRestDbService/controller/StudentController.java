package ru.arkhipov.MyUiRestDbService.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.arkhipov.MyUiRestDbService.dao.StudentsRepository;
import ru.arkhipov.MyUiRestDbService.entity.Student;

@Slf4j
@RestController
public class StudentController {

    private final StudentsRepository studentsRepository;

    @Autowired
    public StudentController(StudentsRepository studentsRepository) {
        this.studentsRepository = studentsRepository;
    }

    @GetMapping({"list", "/"})
    public ModelAndView getAllStudents(){
        var mav = new ModelAndView("list-students");
        mav.addObject("students", studentsRepository.findAll());
        return mav;
    }

    @GetMapping("/addStudentForm")
    public ModelAndView addStudentForm(){
        var mav = new ModelAndView("add-student-form");
        var student = new Student();
        mav.addObject("student", student);
        return mav;
    }

    @PostMapping("saveStudent")
    public RedirectView saveStudent(@ModelAttribute Student student){
        studentsRepository.save(student);
        return new RedirectView("list");
    }

    @GetMapping("showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam int studentId){
        var mav = new ModelAndView("add-student-form");
        var optionalStudent = studentsRepository.findById(studentId);
        var student = new Student();
        if (optionalStudent.isPresent()){
            student = optionalStudent.get();
        }
        mav.addObject("student", student);
        return mav;
    }

    @GetMapping("deleteStudent")
    public RedirectView deleteStudent(@RequestParam int studentId, ModelAndView model){
        studentsRepository.deleteById(studentId);
        return new RedirectView("list");
    }
}
