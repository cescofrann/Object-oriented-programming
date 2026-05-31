package social;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
class Person {
  @Id
  private String code;
  private String name;
  private String surname;

  private ArrayList<String> amici;

  Person() {
    // default constructor is needed by JPA
  }

  Person(String code, String name, String surname) {
    this.code = code;
    this.name = name;
    this.surname = surname;
    amici = new ArrayList<>();
  }


  public void addAmico(Person p){
    amici.add(p.getCode());
    p.getAmici().add(code); 
  }
  
  public ArrayList<String> getAmici() {
    return amici;
  }

  String getCode() {
    return code;
  }

  String getName() {
    return name;
  }

  String getSurname() {
    return surname;
  }

  @Override
  public String toString() {
    return code + " " +name + " " + surname;
  }

  

  //....
}
