package Excercise.Ex05;

public class PermissionService {

    public boolean canPerformAction(User user, Action action) {

        Role role = user.getRole();

        return switch (role) {
            case ADMIN -> true;
            case MODERATOR -> action == Action.LOCK_USER
                    || action == Action.VIEW_PROFILE;
            case USER -> action == Action.VIEW_PROFILE;
            default -> false;
        };
    }
}