
package com.aquib.fintest.testdata;

public class UserData {

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String accountNumber;
    private String expectedBalance;
    private String availableAmount;
    private String transferAmount;

    public UserData() {
    }

    public String getUsername() {
        return username;
    }

    public UserData setUsername(String username) {
        this.username = username;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public UserData setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public UserData setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getLastName() {
        return lastName;
    }

    public UserData setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public UserData setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
        return this;
    }

    public String getExpectedBalance() {
        return expectedBalance;
    }

    public UserData setExpectedBalance(String expectedBalance) {
        this.expectedBalance = expectedBalance;
        return this;
    }

    public String getAvailableAmount() {
        return availableAmount;
    }

    public UserData setAvailableAmount(String availableAmount) {
        this.availableAmount = availableAmount;
        return this;
    }

    public String getTransferAmount() {
        return transferAmount;
    }

    public UserData setTransferAmount(String transferAmount) {
        this.transferAmount = transferAmount;
        return this;
    }
}