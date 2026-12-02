package br.edu.ifba.inf011.chgmanager;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class DAGChangeManager extends ChangeManager {

    private final Map<Subject, Set<Observer>> dictObservers = new HashMap<>();
    private final Set<Subject> pendingChanges = new HashSet<>();
    private Boolean isBatching = Boolean.FALSE;

   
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
    
    
    public void beginBatch() {
        this.isBatching = Boolean.TRUE;
        this.pendingChanges.clear();
    }

    public void endBatch() {
        this.isBatching = Boolean.FALSE;
        this.flush();
    }

    @Override
    public void notifyObservers(Subject subject) {
        if (isBatching) {
            this.pendingChanges.add(subject);
            return;
        }
        this.notifyDirect(subject);
    }

    private void flush() {
        System.out.println("⚡ [DAGChangeManager] Processando lote de mudanças sem redundância...");
        Set<Observer> uniqueObservers = new LinkedHashSet<>();
        for (Subject subject : this.pendingChanges) {
            Set<Observer> observers = this.dictObservers.get(subject);
            if (observers != null)
                uniqueObservers.addAll(observers);
        }

        for (Observer obs : uniqueObservers) {
            obs.update(null);
        }
        this.pendingChanges.clear();
    }

    private void notifyDirect(Subject subject) {
        Set<Observer> observers = this.dictObservers.get(subject);
        if (observers == null)
       	 return;
        System.out.println("[ChangeManager] Orquestrando notificações para o Subject: " + subject);
        observers.stream()
        		   .filter(Objects::nonNull)
        		   .forEach(observer -> observer.update(subject));     
    }
}