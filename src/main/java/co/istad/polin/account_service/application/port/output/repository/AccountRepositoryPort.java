// application/port/output/repository/AccountRepositoryPort.java
package co.istad.polin.account_service.application.port.output.repository;

import co.istad.polin.account_service.data.entity.AccountEntity;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepositoryPort {

    Optional<AccountEntity> findById(UUID id);

    AccountEntity save(AccountEntity accountEntity);
}