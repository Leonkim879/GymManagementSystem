package com.gymmanagement.service;

import com.gymmanagement.model.Member;
import java.util.ArrayList;

public class MemberService {
    private ArrayList<Member> members = new ArrayList<>();

    // Register a new member
    public void addMember(Member member) {

        if (searchMember(member.getMemberId()) != null) {
            System.out.println("Error: This member ID already exists.");
            return;
        }

        members.add(member);
        System.out.println("Member registered successfully!");
    }

    // Display all members
    public void viewAllMembers() {

        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }

        for (Member member : members) {
            member.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Search for a member using their ID
    public Member searchMember(String memberId) {

        for (Member member : members) {

            if (member.getMemberId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }

        return null;
    }

    // Update a member's membership plan
    public boolean updateMember(String memberId, String newPlan) {

        Member member = searchMember(memberId);

        if (member != null) {
            member.setMembershipPlan(newPlan);
            System.out.println("Member updated successfully!");
            return true;
        }

        System.out.println("Member not found.");
        return false;
    }

    // Delete a member
    public boolean deleteMember(String memberId) {

        Member member = searchMember(memberId);

        if (member != null) {
            members.remove(member);
            System.out.println("Member deleted successfully!");
            return true;
        }

        System.out.println("Member not found.");
        return false;
    }
    public int getTotalMembers() {
        return members.size();
    }
}

