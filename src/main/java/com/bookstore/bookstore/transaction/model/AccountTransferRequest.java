package com.bookstore.bookstore.transaction.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountTransferRequest {
    String toAccountNumber;
    String fromAccountNumber;
    Double balance;
}
