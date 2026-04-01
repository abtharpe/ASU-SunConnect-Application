package events;

import notifications.Subject;
import club.Club;
import users.Student;
import notifications.Observer;

public class Event implements Subject {

	private int eventID;

	private Club club;

	private Student createdBy;

	private boolean isApproved;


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
