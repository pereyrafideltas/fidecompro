package model;

import java.io.Serializable;

public abstract class AbstractEntity implements Serializable {

    private final String id;

    protected AbstractEntity(String id){
        this.id = id;
    }

    public String getId(){
        return id;
    }
}
