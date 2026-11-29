package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import soa.dto.MemberRequest;
import soa.dto.MemberResponse;
import soa.entity.Member;
import soa.exception.MemberNotFoundException;
import soa.repo.MemberRepo;

@Service
@Transactional
public class MemberService {

    private final MemberRepo memberRepo;

    public MemberService(MemberRepo memberRepo) {
        this.memberRepo = memberRepo;
    }

    // Create Member
    public MemberResponse createMember(MemberRequest request) {

        if (memberRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }

        Member member = new Member();

        member.setFullName(request.getFullName());
        member.setEmail(request.getEmail());
        member.setPhoneNumber(request.getPhoneNumber());
        member.setGender(request.getGender());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setAddress(request.getAddress());

        Member savedMember = memberRepo.save(member);

        return convertToResponse(savedMember);
    }

    // Get All Members
    @Transactional(readOnly = true)
    public List<MemberResponse> getAllMembers() {
        return memberRepo.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Member By ID
    @Transactional(readOnly = true)
    public MemberResponse getMemberById(Long id) {

        Member member = memberRepo.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with ID: " + id));

        return convertToResponse(member);
    }

    // Update Member
    public MemberResponse updateMember(Long id, MemberRequest request) {

        Member member = memberRepo.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with ID: " + id));

        memberRepo.findByEmail(request.getEmail()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new IllegalArgumentException("Email already exists");
            }
        });

        member.setFullName(request.getFullName());
        member.setEmail(request.getEmail());
        member.setPhoneNumber(request.getPhoneNumber());
        member.setGender(request.getGender());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setAddress(request.getAddress());

        return convertToResponse(memberRepo.save(member));
    }

    // Delete Member
    public void deleteMember(Long id) {

        Member member = memberRepo.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found with ID: " + id));

        memberRepo.delete(member);
    }

    // Convert Entity to Response DTO
    private MemberResponse convertToResponse(Member member) {

        MemberResponse response = new MemberResponse();

        response.setId(member.getId());
        response.setFullName(member.getFullName());
        response.setEmail(member.getEmail());
        response.setPhoneNumber(member.getPhoneNumber());
        response.setGender(member.getGender());
        response.setDateOfBirth(member.getDateOfBirth());
        response.setAddress(member.getAddress());
        response.setCreatedAt(member.getCreatedAt());

        return response;
    }
}