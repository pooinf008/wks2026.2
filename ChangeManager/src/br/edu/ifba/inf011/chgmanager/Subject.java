package br.edu.ifba.inf011.chgmanager;

public interface Subject {
	
    public void attach(Observer observer);
    public void detach(Observer observer);
    public void notifyObservers();
    

}
