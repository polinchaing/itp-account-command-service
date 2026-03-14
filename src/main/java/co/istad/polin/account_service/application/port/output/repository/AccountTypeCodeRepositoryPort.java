// application/port/output/repository/AccountTypeCodeRepositoryPort.java
package co.istad.polin.account_service.application.port.output.repository;

import co.istad.polin.account_service.data.entity.AccountTypeCodeEntity;
import co.istad.polin.common.domain.valueobject.AccountTypeCode;

import java.util.Optional;

public interface AccountTypeCodeRepositoryPort {

    Optional<AccountTypeCodeEntity> findByAccountTypeCode(AccountTypeCode accountTypeCode);
}