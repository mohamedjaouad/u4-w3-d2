package MohamedJaouad.DAO;

import MohamedJaouad.entities.Event;
import MohamedJaouad.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventDAO {

    private final EntityManager entityManager;

    public EventDAO(EntityManager em) {
        this.entityManager = em;
    }
    public void save(Event newEvent) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();

        entityManager.persist(newEvent);

        transaction.commit();
        System.out.println("Evento salvato: " + newEvent);
    }
    public Event findById(long id) {
        Event found = entityManager.find(Event.class, id);
        if (found == null) throw new NotFoundException(id);
        return found;
    }
    public void findByIdAndDelete(long id) {
        Event found = this.findById(id);

        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.remove(found);
        transaction.commit();
        System.out.println("Evento eliminato: " + found);
    }
}
