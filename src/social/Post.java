package social;


import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long code;
    
    private String contenuto;


    @Temporal(value = TemporalType.TIMESTAMP)
    private Long timestamp;
    
    
    @ManyToOne(fetch = FetchType.LAZY)
    private Person account;
    


    public Post() {}
    
    public Post(String contenuto, Person account) {
        this.contenuto = contenuto;
        this.account = account;
        timestamp = System.currentTimeMillis();
    }

 
    public String getCode() {
        return String.valueOf(code);
    }
    public long getTimestamp() {
        return timestamp;
    }    
    public String getContenuto() {
        return contenuto;
    }
    public Person getAccount() {
        return account;
    }
}