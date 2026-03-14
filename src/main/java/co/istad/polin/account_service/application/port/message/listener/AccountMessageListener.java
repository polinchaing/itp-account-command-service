package co.istad.polin.account_service.application.port.message.listener;

import co.istad.polin.account_service.domain.event.AccountFrozenEvent;
import co.istad.polin.account_service.domain.event.MoneyDepositedEvent;
import co.istad.polin.account_service.domain.event.MoneyWithdrawEvent;
import co.istad.polin.common.domain.valueobject.event.AccountCreatedEvent;

public interface AccountMessageListener {

    void on (AccountCreatedEvent accountCreateEvent);

    void on (MoneyDepositedEvent moneyDepositedEvent);

    void on (MoneyWithdrawEvent moneyWithdrawEvent);

    void on(AccountFrozenEvent event);

}
