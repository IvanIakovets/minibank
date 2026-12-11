package ru.minibank.user.feature;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class FeatureToggleService {

    @Value("${feature.toggles.user-create-enabled:true}")
    private boolean userCreateEnabled;

    @Value("${feature.toggles.user-update-enabled:true}")
    private boolean userUpdateEnabled;

    public boolean isUserCreateEnabled() {
        return userCreateEnabled;
    }

    public boolean isUserUpdateEnabled() {
        return userUpdateEnabled;
    }
}