// application/port/output/repository/TransactionRepositoryPort.java
package co.istad.polin.account_service.application.port.output.repository;

import co.istad.polin.account_service.data.entity.TransactionEntity;

public interface TransactionRepositoryPort {

    TransactionEntity save(TransactionEntity transactionEntity);
}