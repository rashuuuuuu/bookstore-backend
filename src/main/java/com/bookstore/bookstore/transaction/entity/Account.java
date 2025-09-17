package com.bookstore.bookstore.transaction.entity;

import com.bookstore.bookstore.entity.abstractentity.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "account")
public class Account extends AbstractEntity {
    @Column(name = "account_number")
    private String accountNumber;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name="balance")
    private Double balance;

}
