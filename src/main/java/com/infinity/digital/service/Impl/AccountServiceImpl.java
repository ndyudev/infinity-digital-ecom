package com.infinity.digital.service.Impl;

import com.infinity.digital.common.AbstractBaseService;
import com.infinity.digital.model.Account;
import com.infinity.digital.repository.AccountRepository;
import com.infinity.digital.service.AccountService;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl extends AbstractBaseService<Account, String, AccountRepository> implements AccountService {
    public AccountServiceImpl(AccountRepository repository) {
        super(repository);
    }
}
