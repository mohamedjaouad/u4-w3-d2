package MohamedJaouad;

import MohamedJaouad.DAO.EventDAO;
import MohamedJaouad.entities.Enum.EventType;
import MohamedJaouad.entities.Event;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u4-w3-d2pu");
    public static void main(String[] args) {


        EntityManager entityManager =  entityManagerFactory.createEntityManager();
        EventDAO eventDAO = new EventDAO(entityManager);

        Event concerto = new Event(
                "Concerto Metal",
                LocalDate.of(2024, 10, 15),
                "Concerto epico",
                EventType.PUBBLICO,
                500
        );

        eventDAO.save(concerto);

//        try {
//            Event found = eventDAO.findById(1);
//            System.out.println(found);
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
//
//        try {
//            eventDAO.findByIdAndDelete(1);
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }
    }
}

