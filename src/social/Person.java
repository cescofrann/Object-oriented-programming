package social;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
class Person {
  @Id
  private String code;
  private String name;
  private String surname;

  @ManyToMany(fetch = FetchType.LAZY)
  private List<Person> amici; //è importante che nella specifica di 

  @ManyToMany(fetch = FetchType.LAZY, mappedBy = "iscritti")
  private List<Group> gruppi;

  @OneToMany(mappedBy = "account")
  List<Post> posts;



  Person() {
    // default constructor is needed by JPA
  }

  Person(String code, String name, String surname) {
    this.code = code;
    this.name = name;
    this.surname = surname;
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

  public void addAmico(Person p2) {
    this.amici.add(p2);
    p2.getAmici().add(this);
  }

  public List<Person> getAmici(){
    return amici;
  }

  public void addGroup(Group g){
    gruppi.add(g);
  }
  
  public List<Group> getGruppi() {
    return gruppi;
  }  
  
  public List<Post> getPosts() {
    return posts;
  }
  //....
}
