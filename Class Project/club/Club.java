package club;

import notifications.Subject;
import users.Student;
import users.Admin;
import notifications.Observer;

public class Club implements Subject {

	private Student createdBy;

	private boolean approvalStatus;

	private Admin clubApprovedBy;

	private int clubID;

	private Array<Membership> memberships;


	/**
	 * @see notifications.Subject#attach(notifications.Observer)
	 *  
	 */
	public void attach(Observer o) {

	}


	/**
	 * @see notifications.Subject#detach(notifications.Observer)
	 */
	public void detach(Observer o) {

	}


	/**
	 * @see notifications.Subject#notifyObservers()
	 *  
	 */
	public void notifyObservers() {

	}

}
