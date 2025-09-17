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
@Table(name="fund_transfer_log")
public class FundTransfer extends AbstractEntity {
    @Column(name="fromAccountNumber")
    String fromAccountNumber;
    @Column(name="toAccountNumber")
    String toAccountNumber;
    @Column(name="amount")
    Double amount;

}
