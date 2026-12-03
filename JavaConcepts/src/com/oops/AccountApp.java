package com.oops;

import com.oops.entity.Account;
import com.oops.entity.CurrentAccount;
import com.oops.entity.SavingsAccount;

import java.time.LocalDate;

public class AccountApp {
    void main(){
        // setting gvalues of static variables using classname directly.
        SavingsAccount.setDailyLimit(10000);
        SavingsAccount.setRateOfInterest(4.0);

        // setting values of instance variable that belong to each object
        // some coming from super class , others from sub-class
        Account savingsAccount = new SavingsAccount(); // 100X -- Super ref = sub-obj - poly
        savingsAccount.setId(1);
        savingsAccount.setBalance(10000);
        savingsAccount.setDateOfCreation(LocalDate.now());

        CurrentAccount.setRateOfInterest(2.0);
        Account currentAccount = new CurrentAccount(); // pure
        currentAccount.setId(100);
        currentAccount.setDateOfCreation(LocalDate.now());
        currentAccount.setBalance(50000);
        currentAccount.setGstNumber("1ZAEMPH4456Z0");

        // Add these accounts in an Array and Iterate over them
        Account[] accounts = new Account[]{savingsAccount, currentAccount};
        for(Account account  :accounts){
            IO.println(account);
        }

    }
}
