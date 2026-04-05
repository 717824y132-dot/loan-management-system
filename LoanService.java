package com.loan.service;
import java.util.List;
import com.loan.model.Loan;
public interface LoanService {
    Loan saveLoan(Loan l);
    List<Loan> getAllLoans();
    void deleteLoan(int id);
    Loan getLoanById(int id);
}
