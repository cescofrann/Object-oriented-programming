package social;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

import jakarta.persistence.TypedQuery;

public class PersonRepository extends GenericRepository<Person, String> {

  public PersonRepository() {
    super(Person.class);
  }

  public void creaAmicizia(Person p1, Person p2) {
    // gli oggetti p1,p2 sono stati creati nella sessione di
    // getPerson(->trovapers->findById) che però è stata chiusa immediatamente dopo
    // la loro estrazione. Sono quindi diventati oggetti detached e bisogna
    // "riattivarli" in una nuova sessione per aggiornarne gli amici (che hanno
    // FetchType.Lazy). Per far ciò il merge restituisce dei nuovi oggetti "attivi"
    // su cui poter lavorare
    JPAUtil.transaction(em -> {
      Person p1Merged = em.merge(p1);
      Person p2Merged = em.merge(p2);

      p1Merged.addAmico(p2Merged);
    });
  }

  public Collection<String> getAmicizie(Person p1) {
    List<String> lista = JPAUtil.executeInContext(() -> {
      Optional<Person> p = findById(p1.getCode());
      return p.get().getAmici().stream().map(Person::getCode).toList();
    });
    return lista;
  }

  
}
