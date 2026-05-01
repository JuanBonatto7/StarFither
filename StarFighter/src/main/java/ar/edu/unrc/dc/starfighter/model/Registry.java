package ar.edu.unrc.dc.starfighter.model;
import java.util.Collection;
import java.util.HashMap;

/**
 * Generic registry for storing and retrieving objects indexed by string keys.
 * Provides a simple facade over HashMap for registering entities and querying available items.
 */
public class Registry<T>{
    private HashMap<String,T> elements;

    /** Initializes empty registry. */
    public Registry(){
        this.elements = new HashMap<>();
    }

    /** Stores element with given key. */
    public void register(String key, T value){
        elements.put(key,value);
    }

    /** Retrieves element by key. */
    public T get(String key){
        return elements.get(key);
    }

    /** Returns all stored elements. */
    public Collection<T> getAll(){
        return elements.values();
    }
    
    /** Returns all registered keys. */
    public Collection<String> getRegisteredKeys(){
        return elements.keySet();
    }
}
