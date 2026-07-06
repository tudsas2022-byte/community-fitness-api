package com.communityfitness.model;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@XmlRootElement(name = "member")
@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;//numbering each member will be better for acccessing data
    private String name;
    private String phoneNumber;
    private String address;
    private String fitnessGoal;

    @ManyToOne(fetch = FetchType.EAGER)//many members can have just one type of membership
    private MembershipPlan membershipPlan;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)//one member will have loads of payments 
    @JsonManagedReference // to handle likw a both way relationship
    private List<Payment> payments = new ArrayList<>();
    
    public Member() {}


    public Member(String name, String phoneNumber, String address, String fitnessGoal, MembershipPlan membershipPlan) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.fitnessGoal = fitnessGoal;
        this.membershipPlan = membershipPlan;
    }

public Long getId() { return id; }

public void setId(Long id){
    this.id = id;
} 


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getFitnessGoal() {
        return fitnessGoal;
    }

    public void setFitnessGoal(String fitnessGoal) {
        this.fitnessGoal = fitnessGoal;
    }

    public MembershipPlan getMembershipPlan() {
        return membershipPlan;
    }

    public void setMembershipPlan(MembershipPlan membershipPlan) {
        this.membershipPlan = membershipPlan;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void addPayment(Payment payment) {
        if (payment != null) {
            payment.setMember(this);
            payments.add(payment);
        }
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                ", fitnessGoal='" + fitnessGoal + '\'' +
                ", membershipPlan=" + (membershipPlan != null ? membershipPlan.getDescription() : "None") +
                '}';
    }
}
    
