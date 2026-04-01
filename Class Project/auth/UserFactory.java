package auth;

import users.User;

public interface UserFactory {

	public User createUser(String role);

}
