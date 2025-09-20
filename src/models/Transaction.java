package models;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Transaction {
    private String id;
    private Instant timestamp;
    private String accountId;
    private String type;
    private BigDecimal amount;
    private String counterpartyAccountId;
    private String description;

    public Transaction(String accountId, String type, BigDecimal amount, String counterpartyAccountId, String description) {
        this.id = UUID.randomUUID().toString();
        this.timestamp = Instant.now();
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.counterpartyAccountId = counterpartyAccountId;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCounterpartyAccountId() {
        return counterpartyAccountId;
    }

    public String getDescription() {
        return description;
    }
}
