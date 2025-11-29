package com.example.demohello;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SoftwareEngineer {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
private String name;
public String techStach;

public SoftwareEngineer() {
    
}

public SoftwareEngineer(Integer id, String name, String techStach) {
    this.id = id;
    this.name = name;
    this.techStach = techStach;
}

public void setId(Integer id) {
    this.id = id;
}
public void setName(String name) {
    this.name = name;
}
public void setTechStach(String techStach) {
    this.techStach = techStach;
}
public Integer getId() {
    return id;
}
public String getName() {
    return name;
}
public String getTechStach() {
    return techStach;
}


@Override 
public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    SoftwareEngineer that = (SoftwareEngineer) o;
    return Objects.equals(id, that.id) && Objects.equals(name, that.name) &&Objects.equals(techStach, that.techStach);

    
  
   
}
@Override
public int hashCode() {
    
    return Objects.hash(id, name, techStach);
}

}
