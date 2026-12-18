package com.example.exam.controller;

import com.example.exam.model.ExamResult;
import com.example.exam.model.Question;
import com.example.exam.repository.ExamResultRepository;
import com.example.exam.repository.QuestionRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
public class ExamController {
    private final QuestionRepository questions;
    private final ExamResultRepository results;
    public ExamController(QuestionRepository questions, ExamResultRepository results) {
        this.questions=questions; this.results=results;
    }

    @GetMapping("/")
    public String home(Authentication auth, Model model) {
        model.addAttribute("username", auth.getName());
        model.addAttribute("questionCount", questions.count());
        model.addAttribute("history", results.findByUsernameOrderBySubmittedAtDesc(auth.getName()));
        return "home";
    }

    @GetMapping("/exam")
    public String exam(Model model) {
        model.addAttribute("questions", questions.findAll());
        return "exam";
    }

    @PostMapping("/exam/submit")
    public String submit(@RequestParam Map<String,String> answers, Authentication auth, Model model) {
        List<Question> all = questions.findAll();
        int score = 0;
        Map<Long,String> selected = new HashMap<>();
        for (Question q : all) {
            String answer = answers.get("q" + q.getId());
            if (answer != null) selected.put(q.getId(), answer);
            if (answer != null && answer.equalsIgnoreCase(q.getCorrectOption())) score++;
        }
        ExamResult result = results.save(new ExamResult(auth.getName(), score, all.size()));
        model.addAttribute("result", result);
        model.addAttribute("questions", all);
        model.addAttribute("selected", selected);
        return "result";
    }
}
