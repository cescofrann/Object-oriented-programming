package social;

import java.security.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Facade class for the social network system.
 * 
 */
public class Social {

  private final PersonRepository personRepository = new PersonRepository();
  private final GroupRepository groupRepository = new GroupRepository();
  private final PostReposistory postRepository = new PostReposistory();

  public Person trovaPers(String code) throws NoSuchCodeException {
    Optional<Person> optional = personRepository.findById(code);
    return optional.orElseThrow(NoSuchCodeException::new);
  }

  public Group trovaGroup(String groupName) throws NoSuchCodeException {
    Optional<Group> optional = groupRepository.findByName(groupName);
    return optional.orElseThrow(() -> new NoSuchCodeException());
  }

  /**
   * Creates a new account for a person
   * 
   * @param code    nickname of the account
   * @param name    first name
   * @param surname last name
   * @throws PersonExistsException in case of duplicate code
   */
  public void addPerson(String code, String name, String surname) throws PersonExistsException {
    Optional<Person> persona = personRepository.findById(code);
    if (persona.isPresent()) {
      throw new PersonExistsException();
    } else {
      personRepository.save(new Person(code, name, surname));
    }
  }

  /**
   * Retrieves information about the person given their account code.
   * The info consists in name and surname of the person, in order, separated by
   * blanks.
   * 
   * @param code account code
   * @return the information of the person
   * @throws NoSuchCodeException if a person with that code does not exist
   */
  public String getPerson(String code) throws NoSuchCodeException {
    Person p = trovaPers(code);
    return p.toString();
  }

  /**
   * Define a friendship relationship between two persons given their codes.
   * <p>
   * Friendship is bidirectional: if person A is adding as friend person B, that
   * means
   * that person B automatically adds as friend person A.
   * 
   * @param codePerson1 first person code
   * @param codePerson2 second person code
   * @throws NoSuchCodeException in case either code does not exist
   */
  public void addFriendship(String codePerson1, String codePerson2)
      throws NoSuchCodeException {
    Person p1 = trovaPers(codePerson1);
    Person p2 = trovaPers(codePerson2);
    personRepository.creaAmicizia(p1, p2);
  }

  /**
   * Retrieve the collection of their friends given the code of a person.
   *
   * @param codePerson code of the person
   * @return the list of person codes
   * @throws NoSuchCodeException in case the code does not exist
   */
  public Collection<String> listOfFriends(String codePerson)
      throws NoSuchCodeException {
    Person p = trovaPers(codePerson);

    return personRepository.getAmicizie(p);
  }

  public Collection<String> listOfFriends(Person person) {
    return personRepository.getAmicizie(person);
  }

  /**
   * Creates a new group with the given name
   * 
   * @param groupName name of the group
   * @throws GroupExistsException if a group with given name does not exist
   */
  public void addGroup(String groupName) throws GroupExistsException {
    Optional<Group> g = groupRepository.findByName(groupName);
    if (g.isPresent())
      throw new GroupExistsException();
    else {
      Group g1 = new Group(groupName);
      groupRepository.save(g1);
    }
  }

  /**
   * Deletes the group with the given name
   * 
   * @param groupName name of the group
   * @throws NoSuchCodeException if a group with given name does not exist
   */
  public void deleteGroup(String groupName) throws NoSuchCodeException {
    Group g = trovaGroup(groupName);
    groupRepository.delete(g);
  }

  /**
   * Modifies the group name
   * 
   * @param groupName name of the group
   * @throws NoSuchCodeException  if the original group name does not exist
   * @throws GroupExistsException if the target group name already exist
   */
  public void updateGroupName(String groupName, String newName) throws NoSuchCodeException, GroupExistsException {
    Group g = trovaGroup(groupName);
    Optional<Group> g2 = groupRepository.findByName(newName);
    if (g2.isEmpty()) {
      g.setName(newName);
      groupRepository.update(g);
    } else {
      throw new GroupExistsException();
    }
  }

  /**
   * Retrieves the list of groups.
   * 
   * @return the collection of group names
   */
  public Collection<String> listOfGroups() {
    return groupRepository.findAll().stream().map(Group::toString).toList();
  }

  /**
   * Add a person to a group
   * 
   * @param codePerson person code
   * @param groupName  name of the group
   * @throws NoSuchCodeException in case the code or group name do not exist
   */
  public void addPersonToGroup(String codePerson, String groupName) throws NoSuchCodeException {
    Group g = trovaGroup(groupName);
    Person p = trovaPers(codePerson);

    JPAUtil.transaction(em -> {
      Group gp = em.merge(g);
      Person pp = em.merge(p);

      gp.addIscritto(pp);
      pp.addGroup(gp);

      em.merge(pp);
      em.merge(gp);
    });
  }

  /**
   * Retrieves the list of people on a group
   * 
   * @param groupName name of the group
   * @return collection of person codes
   */
  public Collection<String> listOfPeopleInGroup(String groupName) {
    return groupRepository.getGroupIsc(groupName);
  }

  /**
   * Retrieves the code of the person having the largest
   * group of friends
   * 
   * @return the code of the person
   */
  public String personWithLargestNumberOfFriends() {
    return JPAUtil.executeInContext( () ->
          personRepository.findAll().stream()
          .max(Comparator.comparingInt(p -> p.getAmici().size()))
          .map(Person::getCode)
          .orElse(null));
    
  }

  /**
   * Find the name of group with the largest number of members
   * 
   * @return the name of the group
   */
  public String largestGroup() {
    return JPAUtil.executeInContext(()->{
      return groupRepository.findAll().stream()
        .max(Comparator.comparingInt(g->g.getIscritti().size()))
        .map(Group::getName).orElse(null);
    });
  }

  /**
   * Find the code of the person that is member of
   * the largest number of groups
   * 
   * @return the code of the person
   */
  public String personInLargestNumberOfGroups() {
    return JPAUtil.executeInContext( () ->
        personRepository.findAll().stream()
          .max(Comparator.comparingInt(
                  p -> p.getGruppi().size()))
          .map(Person::getCode).orElse(null)
      );
  }

  // R5

  private Person trovaPersUnSafe(String code){
    return personRepository.findById(code).get();
  }
  /**
   * add a new post by a given account
   * 
   * @param authorCode the id of the post author
   * @param text       the content of the post
   * @return a unique id of the post
   */
  public String post(String authorCode, String text) {
    Person autore = trovaPersUnSafe(authorCode);
    Post p = new Post(text, autore);
    postRepository.save(p);
    return p.getCode();
  }

  /**
   * retrieves the content of the given post
   * 
   * @param pid the id of the post
   * @return the content of the post
   */
  public String getPostContent(String pid) {
    Post p = postRepository.findById(pid).get();
    return p.getContenuto(); 
  }

  /**
   * retrieves the timestamp of the given post
   * 
   * @param pid the id of the post
   * @return the timestamp of the post
   */
  public long getTimestamp(String pid) {
    Post p = postRepository.findById(pid).get();
    return p.getTimestamp();
  }

  /**
   * returns the list of post of a given author paginated
   * 
   * @param author     author of the post
   * @param pageNo     page number (starting at 1)
   * @param pageLength page length
   * @return the list of posts id
   */
  public List<String> getPaginatedUserPosts(String author, int pageNo, int pageLength) {
    return JPAUtil.executeInContext(()->{
      Person p = personRepository.findById(author).get();

      int inizio = pageLength*(pageNo-1);
      int fine = inizio+pageLength;
      fine = fine>p.getPosts().size()-1?fine-1:fine;
      Comparator<Post> c= (p1,p2)->Long.compare(p1.getTimestamp(), p2.getTimestamp());

      return p.getPosts().stream().sorted(c.reversed()).map(Post::getCode).toList().subList(inizio, fine);
    });
  }

  /**
   * returns the paginated list of post of friends.
   * The returned list contains the author and the id of a post separated by ":"
   * 
   * @param author     author of the post
   * @param pageNo     page number (starting at 1)
   * @param pageLength page length
   * @return the list of posts key elements
   */
  public List<String> getPaginatedFriendPosts(String utente, int pageNo, int pageLength) {
    return JPAUtil.executeInContext(()->{
      List<Person> lista = personRepository.findById(utente).get().getAmici();

      Comparator<Post> c= (p1,p2)->Long.compare(p1.getTimestamp(), p2.getTimestamp());
      
      
      List<String> ris = lista.stream().flatMap(a->
        a.getPosts().stream().map(p->a.getCode()+":"+p.getCode()+"-"+p.getTimestamp())).sorted((s1, s2)->{
          String t1 = s1.split("-")[1];
          String t2 = s2.split("-")[1];
          return Long.compare(Long.valueOf(t2), Long.valueOf(t1));
        }).map(s->s.split("-")[0])
        .toList();
        
        int inizio = pageLength*(pageNo-1);
        int fine = inizio+pageLength;
        fine = fine>ris.size()-1?fine-1:fine;
      return ris.subList(inizio, fine);
    });

  }

}