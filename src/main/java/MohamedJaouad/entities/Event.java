package MohamedJaouad.entities;

import MohamedJaouad.entities.Enum.EventType;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "evento")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id")
    private long id;

    @Column(name = "event_title", nullable = false)
    private String title;

    @Column(name = "data_evento", nullable = false)
    private LocalDate dataEvento;

    @Column(name = "descrizione")
    private String descrizione;

    @Column(name = "eventType_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private EventType eventType;

    @Column(name = "numero_partecipanti", nullable = false)
    private int numMaxPartecipanti;


    public Event() {}


    public Event(String title, LocalDate dataEvento, String descrizione,
                 EventType eventType, int numMaxPartecipanti) {
        this.title = title;
        this.dataEvento = dataEvento;
        this.descrizione = descrizione;
        this.eventType = eventType;
        this.numMaxPartecipanti = numMaxPartecipanti;
    }

    public long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public LocalDate getDataEvento() {
        return dataEvento;
    }
    public String getDescrizione() {
        return descrizione;
    }
    public EventType getEventType() {
        return eventType;
    }
    public int getNumMaxPartecipanti() {
        return numMaxPartecipanti;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }
    public void setNumMaxPartecipanti(int numMaxPartecipanti) {
        this.numMaxPartecipanti = numMaxPartecipanti;
    }
    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", dataEvento=" + dataEvento +
                ", descrizione='" + descrizione + '\'' +
                ", eventType=" + eventType +
                ", numMaxPartecipanti=" + numMaxPartecipanti +
                '}';
    }
}
