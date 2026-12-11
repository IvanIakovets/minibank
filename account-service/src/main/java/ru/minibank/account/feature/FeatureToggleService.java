package ru.minibank.account.feature;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FeatureToggleService {

    @Value("${feature.toggles.account-create-enabled:true}")
    private boolean accountCreateEnabled;

    @Value("${feature.toggles.account-update-enabled:true}")
    private boolean accountUpdateEnabled;

    public boolean isAccountCreateEnabled() {
        return accountCreateEnabled;
    }

    public boolean isAccountUpdateEnabled() {
        return accountUpdateEnabled;
    }
}