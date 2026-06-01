package social;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Gruppo") //devo specificare il nome perché in sql "group" è una parola riservata che causa conflitto. Nella query faccio comunque riferimento al nome dell'erntità
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(unique = true, nullable = false)
    private String name;

    @ManyToMany(fetch = FetchType.LAZY)
    List<Person> iscritti;




    public Group(String name) {
        this.name = name;
    }

    public Group() {}


    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }


    public void addIscritto(Person p) {
        iscritti.add(p);
    }

    public List<Person> getIscritti() {
        return iscritti;
    }

    @Override
    public String toString() {
        return name;
    }

}
