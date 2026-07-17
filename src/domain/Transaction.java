package domain;

import java.time.LocalDateTime;

public class Transaction {
    private String accountNumber;
    private String id;
    private double amount;
    private LocalDateTime timestamp;
    private String note;
    private  Type type;

    public Transaction(String accountNumber, String id, double amount, LocalDateTime timestamp, String note, Type type) {
        this.accountNumber = accountNumber;
        this.id = id;
        this.amount = amount;
        this.timestamp = timestamp;
        this.note = note;
        this.type = type;
    }
}
