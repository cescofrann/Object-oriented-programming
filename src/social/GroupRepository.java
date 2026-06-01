package social;

import java.util.Collection;
import java.util.Optional;

import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

public class GroupRepository extends GenericRepository<Group, Long>{

    protected GroupRepository() {
        super(Group.class);
    }

    public Optional<Group> findByName(String groupName){
        Optional<Group> o = Optional.ofNullable(JPAUtil.withEntityManager(em->{
            try{
                TypedQuery<Group> q = em.createQuery("select g from Group g where g.name = :nome", Group.class);
                q.setParameter("nome", groupName);
                return q.getSingleResult();
            }catch(NoResultException e){
                return null;
            }
            
        }));

        return o;
    }

    public Collection<String> getGroupIsc(String name){
        return JPAUtil.executeInContext(()->{
            Group g = findByName(name).get();
            return g.getIscritti().stream().map(Person::getCode).toList();
        });
    }

}
