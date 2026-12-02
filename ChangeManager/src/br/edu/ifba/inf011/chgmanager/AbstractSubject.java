package br.edu.ifba.inf011.chgmanager;

public abstract class AbstractSubject implements Subject{

	private String name;
	
	public AbstractSubject(String name) {
		this.name = name;
	}
	
	
    public void attach(Observer observer) {
        ChangeManager.instance().register(this, observer);
    }

    public void detach(Observer observer) {
        ChangeManager.instance().unregister(this, observer);
    }

    public void notifyObservers() {
        ChangeManager.instance().notifyObservers(this);
    }
    
    public String toString() {
    	return this.name;
    }
}
