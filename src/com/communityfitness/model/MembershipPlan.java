package com.communityfitness.model;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@XmlRootElement(name = "membershipPlan")
@Entity
public class MembershipPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;// this will be for the plan itself

    private int planId; // this will be the curation
    private String description;
    private double totalCost;

    @OneToMany(mappedBy = "membershipPlan", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference //relationahip handeling
    private List<Member> members = new ArrayList<>();// member list for this plan 


    public MembershipPlan() {}

    public MembershipPlan(String description, double totalCost, int planId) {
        this.planId = planId;
        this.description = description;
        this.totalCost = totalCost;
    }


    public void addMember(Member member) {
        if (member != null) {
            members.add(member);
            member.setMembershipPlan(this);
        }
    }
    //public MembershipPlan() {
       // this.members = new ArrayList<>();
   // }

    // Getters and Setters
    public Long  getId() {
        return id;
    }

public void setId(Long id){
    this.id = id;
}

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public List<Member> getMembers() {
        return members; }

    public void setMembers(List<Member> members) { 
        this.members = members; }

    @Override
    public String toString() {
        return "MembershipPlan{" +
                "id=" + id +
                ", planId=" + planId +
                ", description='" + description + '\'' +
                ", totalCost=" + totalCost +
                '}';
    }
}
