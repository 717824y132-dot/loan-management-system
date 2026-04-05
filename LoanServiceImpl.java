package com.loan.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.loan.model.Loan;
import com.loan.repository.LoanRepository;
import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {
    @Autowired
    private LoanRepository repo;

    public Loan saveLoan(Loan l) {
        return repo.save(l);
    }
    public List<Loan> getAllLoans() {
        return repo.findAll();
    }
    public void deleteLoan(int id) {
        repo.deleteById(id);
    }
    public Loan getLoanById(int id) {
        return repo.findById(id).orElse(null);
    }
}
