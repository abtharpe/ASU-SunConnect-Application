package users;

import notifications.Observer;
import club.Membership;

public class Student extends User implements Observer {

	private Array<Membership> memberships;

	public void viewClubPage() {

	}

	public void viewClubMembers() {

	}


	/**
	 * @see notifications.Observer#update(int)
	 *  
	 */
	public void update(int eventInfo) {

	}

}
