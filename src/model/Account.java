package model;

public class Account {
    private String accountId;
    private String ownerName;

    public Account(String accountId, String ownerName) {
        this.accountId = accountId;
        this.ownerName = ownerName;
    }

    public String getAccountId() { return accountId; }
    public String getOwnerName() { return ownerName; }

    @Override
    public String toString() {
        return String.format("Account{accountId='%s', ownerName='%s'}", accountId, ownerName);
    }
}