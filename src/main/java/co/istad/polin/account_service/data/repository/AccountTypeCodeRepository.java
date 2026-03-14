
package co.istad.polin.account_service.data.repository;

import co.istad.polin.account_service.application.port.output.repository.AccountTypeCodeRepositoryPort;
import co.istad.polin.account_service.data.entity.AccountTypeCodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountTypeCodeRepository extends JpaRepository<AccountTypeCodeEntity, UUID>,
        AccountTypeCodeRepositoryPort {
}