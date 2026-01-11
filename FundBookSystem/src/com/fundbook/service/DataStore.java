package com.fundbook.service;

import com.fundbook.model.*;
import java.util.*;

public class DataStore {
    private static final Map<String, User> users = new HashMap<>();
    private static final Map<String, List<Transaction>> ledgers = new HashMap<>();

    static {
        registerUser("admin", "123");
    }

    public static User login(String user, String pass) {
        User u = users.get(user);
        return (u != null && u.checkPassword(pass)) ? u : null;
    }

    public static boolean registerUser(String user, String pass) {
        if (users.containsKey(user)) return false;
        String newId = UUID.randomUUID().toString();
        users.put(user, new User(user, pass, newId));
        ledgers.put(newId, new ArrayList<>());
        return true;
    }

    public static boolean grantAccess(String ledgerId, String newUser, String newPass) {
        if (users.containsKey(newUser)) return false;
        users.put(newUser, new User(newUser, newPass, ledgerId));
        return true;
    }

    public static void addTransaction(String ledgerId, Transaction t) {
        ledgers.computeIfAbsent(ledgerId, k -> new ArrayList<>()).add(t);
    }

    public static List<Transaction> getTransactions(String ledgerId) {
        return ledgers.getOrDefault(ledgerId, new ArrayList<>());
    }

    public static double getBalance(String ledgerId) {
        return getTransactions(ledgerId).stream().mapToDouble(Transaction::getSignedAmount).sum();
    }
}