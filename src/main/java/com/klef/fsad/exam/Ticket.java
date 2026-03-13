
package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String status;
    private LocalDate date;

    public Ticket() {}

    public Ticket(String name, String status, LocalDate date) {
        this.name = name;
        this.status = status;
        this.date = date;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getStatus() { return status; }
    public LocalDate getDate() { return date; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setStatus(String status) { this.status = status; }
    public void setDate(LocalDate date) { this.date = date; }
}
