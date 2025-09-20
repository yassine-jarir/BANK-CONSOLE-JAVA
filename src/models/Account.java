package models;

import java.math.BigDecimal;
import java.util.UUID;

public class Account {
    private String rib;
    private String accountType;
    private BigDecimal solde;
    private boolean actif;

    public Account(String rib, String accountType, BigDecimal solde, boolean actif) {
        this.rib = rib;
        this.accountType = accountType;
        this.solde = solde;
        this.actif = actif;
    }

    public Account(String accountType, BigDecimal solde) {
        this.rib = generateRib();
        this.accountType = accountType;
        this.solde = solde;
        this.actif = true;
    }

    private String generateRib() {
        String uuid = UUID.randomUUID().toString();

        String rib = "BK-" + uuid.substring(0, 4).toUpperCase() + "-" + uuid.substring(24, 28);

        return rib;
    }

    public String getRib() {
        return rib;
    }

    public String getAccountType() {
        return accountType;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public boolean isActif() {
        return actif;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }


}
