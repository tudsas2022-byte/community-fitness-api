package com.communityfitness.model;


import java.time.LocalDate;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import com.fasterxml.jackson.annotation.JsonBackReference;

@XmlRootElement(name = "payment")
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private double amount;

    @ManyToOne(fetch = FetchType.EAGER)
    @JsonBackReference // to handle both way relationship
    private Member member;


    public Payment() {}

    public Payment(LocalDate date, double amount, Member member) {
        this.date = date;
        this.amount = amount;
        setMember(member);
    }

public Long getId(){return id;}

public  LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }


    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("No payment detected.");
        }
        this.amount = amount;
    }

    public Member getMember() { return member; }

    public void setMember(Member member) {
        this.member = member;
    }

@Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", date=" + date +
                ", amount=" + amount +
                ", member=" + (member != null ? member.getName() : "None") +
                '}';
    }
}