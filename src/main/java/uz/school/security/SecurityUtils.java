package uz.school.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import uz.school.exception.AppException;

@Component
public class SecurityUtils {

    public boolean isAuthenticated() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) return false;
        Object principal = auth.getPrincipal();
        return principal != null && !"anonymousUser".equals(principal);
    }

    public String getCurrentUserIdentifier() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal == null) {
            throw new AppException("User not authenticated");
        }
        return principal.toString();
    }

    public String getCurrentUserRole() {
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .findFirst()
                .orElseThrow(() -> new AppException("User has no role"))
                .getAuthority();
    }

    public boolean isSchool() {
        return "ROLE_SCHOOL".equals(getCurrentUserRole());
    }

    public boolean isStudent() {
        return "ROLE_STUDENT".equals(getCurrentUserRole());
    }
}
