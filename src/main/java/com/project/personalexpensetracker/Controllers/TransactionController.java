package com.project.personalexpensetracker.Controllers;

import com.project.personalexpensetracker.Models.Category;
import com.project.personalexpensetracker.Models.Transactions;
import com.project.personalexpensetracker.Models.Type;
import com.project.personalexpensetracker.Models.Users;
import com.project.personalexpensetracker.Services.TransactionService;
import com.project.personalexpensetracker.Services.UserRegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/api/transactions/")
public class TransactionController {

    private final TransactionService transactionService;
    private final UserRegistrationService userRegistrationService;

    public TransactionController(TransactionService transactionService, UserRegistrationService userRegistrationService) {
        this.transactionService = transactionService;
        this.userRegistrationService = userRegistrationService;
    }

    @GetMapping("/dashboard")
    public String transactionDashboard(Model model, Principal principal) {
        String username = principal.getName();
        if (username == null) {
            return "redirect:/api/auth/login";
        }
        List<Transactions> transactions = transactionService.GetTransactionsByUser(username);
        model.addAttribute("transaction", transactions);

        double totalIncome = transactions.stream().filter(t -> "income".equalsIgnoreCase(String.valueOf(t.getType()))).mapToDouble(t -> t.getAmount()).sum();

        double totalExpense = transactions.stream().filter(t -> "expense".equalsIgnoreCase(String.valueOf(t.getType()))).mapToDouble(t -> t.getAmount()).sum();

        long totalTransactionCount = transactions.size();

        double totalBalance = totalIncome - totalExpense;

        model.addAttribute("totalIncome", totalIncome);
        model.addAttribute("totalExpense", totalExpense);
        model.addAttribute("totalTransactionCount", totalTransactionCount);
        model.addAttribute("totalBalance", totalBalance);

        return "dashboard";
    }

    @GetMapping("/addNewTransaction")
    public String addTransactionForm(Model model) {

        model.addAttribute("transaction", new Transactions());
        model.addAttribute("types", Type.values());
        model.addAttribute("categories", Category.values());

        return "addTransactionForm";
    }

    @PostMapping("/addNewTransaction")
    public String addTransaction(@ModelAttribute("transaction") Transactions transaction, Principal principal) {

        if (principal == null) {
            return "redirect:/api/auth/login";
        }

        String username = principal.getName();

        Users currentUser = userRegistrationService.findByUsername(username);

        transaction.setUser(currentUser);

        transactionService.CreateNewTransaction(transaction);

        return "redirect:/api/transactions/dashboard";
    }

    @GetMapping("/viewAll")
    public String viewAllTransactions(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/api/auth/login";
        }
        String username = principal.getName();
        List<Transactions> transactions = transactionService.GetTransactionsByUser(username);

        model.addAttribute("transaction", transactions);
        return "viewAllTransactions";
    }

    @GetMapping("/deleteTransaction/{id}")
    public String deleteTransaction(@PathVariable(value = "id") Long id, Principal principal){
        if(principal == null){
            return "redirect:/api/auth/login";
        }
        String username = principal.getName();

       Transactions transaction= transactionService.DeleteTransactionByUsernameAndId(username, id);

        return "redirect:/api/transactions/viewAll";
    }

    @GetMapping("/editTransaction/{id}")
    public String editTransactionForm(@PathVariable(value = "id") Long id, Model model, Principal principal){
        if(principal == null){
            return "redirect:/api/auth/login";
        }
        String username = principal.getName();
        Transactions transaction = transactionService.GetTransactionByUsernameAndId(username, id);

        model.addAttribute("transaction", transaction);

        return "editTransactionForm";
    }

    @PostMapping("/editTransaction/{id}")
    public String editTransaction(@PathVariable(value = "id") Long id, Principal principal,
                                  @ModelAttribute("transaction") Transactions transactionToUpdate,
                                  Model model) {
        if (principal == null) {
            return "redirect:/api/auth/login";
        }

        String username = principal.getName();
        Users currentUser = userRegistrationService.findByUsername(username);

        Transactions existingTransaction = transactionService.GetTransactionByUsernameAndId(username, id);

        existingTransaction.setDescription(transactionToUpdate.getDescription());
        existingTransaction.setAmount(transactionToUpdate.getAmount());
        existingTransaction.setType(transactionToUpdate.getType());
        existingTransaction.setCategory(transactionToUpdate.getCategory());
        existingTransaction.setUser(currentUser);

        transactionService.CreateNewTransaction(existingTransaction);

        return "redirect:/api/transactions/viewAll";

    }

}
