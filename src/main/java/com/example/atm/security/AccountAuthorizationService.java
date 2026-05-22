package com.example.atm.security;

import com.example.atm.entity.Account;
import com.example.atm.entity.AppUser;
import com.example.atm.entity.UserRole;
import com.example.atm.exception.ForbiddenOperationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AccountAuthorizationService {

    private final CurrentUserService currentUserService;

    public AccountAuthorizationService(CurrentUserService currentUserService) {
        this.currentUserService = currentUserService;
    }

    public void verifyCanAccess(Account account) {
        if (hasRole(UserRole.ADMIN)) {
            return;
        }

        AppUser currentUser = currentUserService.getCurrentUser();
        if (!account.getOwner().getId().equals(currentUser.getId())) {
            throw new ForbiddenOperationException();
        }
    }

    private boolean hasRole(UserRole role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return false;
        }

        String roleName = "ROLE_" + role.name();
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> roleName.equals(authority.getAuthority()));
    }
}
