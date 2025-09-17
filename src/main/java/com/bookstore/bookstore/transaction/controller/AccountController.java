package com.bookstore.bookstore.transaction.controller;
import com.bookstore.bookstore.model.ServerResponse;
import com.bookstore.bookstore.transaction.model.AccountTransferRequest;
import com.bookstore.bookstore.transaction.service.AcountBalanceTransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.bookstore.bookstore.constants.ApiConstants.UPDATE;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transfer")
public class AccountController {
    @Autowired
   private AcountBalanceTransferService accountBalanceTransferService;
    @PostMapping(UPDATE)
    public ServerResponse<?> TransferBalance(@Valid @RequestBody AccountTransferRequest accountTransferRequest) {
        return accountBalanceTransferService.transferBalance(accountTransferRequest);
    }

}
