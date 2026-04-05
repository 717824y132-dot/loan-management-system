package com.loan.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.loan.model.Loan;
import com.loan.service.LoanService;

@Controller
public class LoanController {
    @Autowired
    private LoanService service;
    @GetMapping("/")
    public String home() {
        return "index";
    }
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("loan", new Loan());
        return "add_loan";
    }
    @PostMapping("/save")
    public String save(Loan l) {
        service.saveLoan(l);
        return "redirect:/view";
    }
    @GetMapping("/view")
    public String viewLoans(Model model) {
        model.addAttribute("loans", service.getAllLoans());
        return "view_loans";
    }




    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.deleteLoan(id);
        return "redirect:/view";
    }
}
