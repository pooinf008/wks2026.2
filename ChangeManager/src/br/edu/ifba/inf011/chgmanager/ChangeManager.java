package br.edu.ifba.inf011.chgmanager;

public abstract class ChangeManager {

    private static ChangeManager instance;

    public static synchronized ChangeManager instance() {
        if (ChangeManager.instance == null) {
        	ChangeManager.instance = new SimpleChangeManager();
        }
        return ChangeManager.instance;
    }

    public static synchronized void registerInstance(ChangeManager customManager) {
    	ChangeManager.instance = customManager;
    }

    public abstract void register(Subject subject, Observer observer);
    public abstract void unregister(Subject subject, Observer observer);
    public abstract void notifyObservers(Subject subject);
}