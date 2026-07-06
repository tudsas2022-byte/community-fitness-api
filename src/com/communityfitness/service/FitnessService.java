package com.communityfitness.service;

import com.communityfitness.model.Member;
import com.communityfitness.model.Payment;
import com.communityfitness.model.MembershipPlan;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
//i wanted to put all dao crud into one file 
public class FitnessService {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");

    //member methods 
    public void addMember(Member member) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(member);
        em.getTransaction().commit();
        em.close();
    }

    public Member getMemberById(Long id) {
        EntityManager em = emf.createEntityManager();
        Member m = em.find(Member.class, id);
        em.close();
        return m;
    }

    public List<Member> getAllMembers() {
        EntityManager em = emf.createEntityManager();
        List<Member> members = em.createQuery("SELECT m FROM Member m", Member.class).getResultList();
        em.close();
        return members;
    }

    public void updateMember(Member member) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(member);
        em.getTransaction().commit();
        em.close();
    }

    // payment ones 
    public void addPayment(Payment payment) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(payment);
        em.getTransaction().commit();
        em.close();
    }

    public Payment getPaymentById(Long id) {
        EntityManager em = emf.createEntityManager();
        Payment p = em.find(Payment.class, id);
        em.close();
        return p;
    }

    public List<Payment> getPaymentsByMember(Member member) {
        EntityManager em = emf.createEntityManager();
        List<Payment> payments = em.createQuery("SELECT p FROM Payment p WHERE p.member = :member", Payment.class)
                .setParameter("member", member)
                .getResultList();
        em.close();
        return payments;
    }

    public List<Payment> getAllPayments() {
        EntityManager em = emf.createEntityManager();
        List<Payment> payments = em.createQuery("SELECT p FROM Payment p", Payment.class).getResultList();
        em.close();
        return payments;
    }

    // membership ones 
    public void addPlan(MembershipPlan plan) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(plan);
        em.getTransaction().commit();
        em.close();
    }

    public MembershipPlan getPlanById(Long id) {
        EntityManager em = emf.createEntityManager();
        MembershipPlan plan = em.find(MembershipPlan.class, id);
        em.close();
        return plan;
    }

    public List<MembershipPlan> getAllPlans() {
        EntityManager em = emf.createEntityManager();
        List<MembershipPlan> plans = em.createQuery("SELECT p FROM MembershipPlan p", MembershipPlan.class).getResultList();
        em.close();
        return plans;
    }

    public void updatePlan(MembershipPlan plan) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(plan);
        em.getTransaction().commit();
        em.close();
    }

}