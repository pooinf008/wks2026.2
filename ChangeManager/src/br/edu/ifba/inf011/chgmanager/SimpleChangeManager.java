package br.edu.ifba.inf011.chgmanager;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class SimpleChangeManager extends ChangeManager {

 private final Map<Subject, Set<Observer>> dictObservers = new HashMap<>();

 @Override
 public void register(Subject subject, Observer observer) {
	 this.dictObservers.computeIfAbsent(subject, _ -> new LinkedHashSet<>()).add(observer);
 }

 @Override
 public void unregister(Subject subject, Observer observer) {
     Set<Observer> observers = this.dictObservers.get(subject);
     if(observers == null)
    	 return;
     observers.remove(observer);
     if (observers.isEmpty())
    	 this.dictObservers.remove(subject);
 }

 @Override
 public void notifyObservers(Subject subject) {
     Set<Observer> observers = this.dictObservers.get(subject);
     if (observers == null)
    	 return;
     System.out.println("[ChangeManager] Orquestrando notificações para o Subject: " + subject);
     observers.stream()
     		   .filter(Objects::nonNull)
     		   .forEach(observer -> observer.update(subject));     
 }    

}
