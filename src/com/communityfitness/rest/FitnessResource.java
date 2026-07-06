package com.communityfitness.rest;

import com.communityfitness.model.Member;
import com.communityfitness.model.Payment;
import com.communityfitness.model.MembershipPlan;
import com.communityfitness.service.FitnessService;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.time.LocalDate;
import java.util.List;

@Path("/fitness")
public class FitnessResource {

    private FitnessService service = new FitnessService();
//member end points 

    @GET
    @Path("/members")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Member> getAllMembers() {
        return service.getAllMembers();
    }

    @GET
    @Path("/members/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Member getMemberById(@PathParam("id") Long id) {
        return service.getMemberById(id);
    }

    @POST
    @Path("/members")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public void addMember(Member member) {
        service.addMember(member);
    }

    @PUT
    @Path("/members/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public void updateMember(@PathParam("id") Long id, Member member) {
        member.setId(id); 
        service.updateMember(member);
    }

    // payment endpoints

    @GET
    @Path("/payments")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Payment> getAllPayments() {
        return service.getAllPayments();
    }

    @GET
    @Path("/payments/member/{memberId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Payment> getPaymentsByMember(@PathParam("memberId") Long memberId) {
        Member member = service.getMemberById(memberId);
        return service.getPaymentsByMember(member);
    }

    @POST
    @Path("/payments")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public void addPayment(Payment payment) {
        service.addPayment(payment);
    }

    // membership endpoints

    @GET
    @Path("/plans")
    @Produces(MediaType.APPLICATION_JSON)
    public List<MembershipPlan> getAllPlans() {
        return service.getAllPlans();
    }

    @GET
    @Path("/plans/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public MembershipPlan getPlanById(@PathParam("id") Long id) {
        return service.getPlanById(id);
    }

    @POST
    @Path("/plans")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public void addPlan(MembershipPlan plan) {
        service.addPlan(plan);
    }

    @PUT
    @Path("/plans/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public void updatePlan(@PathParam("id") Long id, MembershipPlan plan) {
        plan.setId(id); 
        service.updatePlan(plan);
    }

}
