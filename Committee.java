package daniel_dzyuba_ron_briskin;

import java.util.ArrayList;
import java.io.Serializable;

public class Committee implements Serializable {
    private static final long serialVersionUID = 1L;
    private String committeeName;
    private ArrayList<Lecturer> committeeMembers;
    private Lecturer committeeHead;
    private String memberDegree;

    public Committee(String committee_Name, ArrayList<Lecturer> committee_Members, Lecturer committee_Head, String memberDegree) throws CollegeExceptions.NonDoctorChairmanException {
        if (!(committee_Head instanceof DoctorLecturer)) {
            throw new CollegeExceptions.NonDoctorChairmanException("Committee chairman must be at least a Doctor");
        }
        this.committeeName = committee_Name;
        this.committeeMembers = committee_Members;
        this.committeeHead = committee_Head;
        this.memberDegree = memberDegree;
    }

    public String getCommitteeName() { return committeeName; }
    public ArrayList<Lecturer> getCommitteeMembers() { return committeeMembers; }
    public Lecturer getCommitteeHead() { return committeeHead; }
    public String getMemberDegree() { return memberDegree; }

    public void setCommitteeName(String committeeName) { this.committeeName = committeeName; }
    public void setCommitteeMembers(ArrayList<Lecturer> committeeMembers) { this.committeeMembers = committeeMembers; }
    public void setCommitteeHead(Lecturer committeeHead) throws CollegeExceptions.NonDoctorChairmanException {
        if (!(committeeHead instanceof DoctorLecturer)) {
            throw new CollegeExceptions.NonDoctorChairmanException("Committee chairman must be at least a Doctor");
        }
        this.committeeHead = committeeHead;
    }
    public void setMemberDegree(String memberDegree) { this.memberDegree = memberDegree; }

    public void addMember(Lecturer lecturer) throws CollegeExceptions.CommitteeDegreeMismatchException {
        if (memberDegree == null) {
            memberDegree = lecturer.getDegree_Name();
        } else if (!lecturer.getDegree_Name().equalsIgnoreCase(memberDegree)) {
            throw new CollegeExceptions.CommitteeDegreeMismatchException("All committee members must have the same degree: " + memberDegree);
        }
        committeeMembers.add(lecturer);
    }
    public boolean isMemberInCommittee(Lecturer lecturer) {
        for (Lecturer member : committeeMembers) {
            if (member != null && member.getLecturerName().equalsIgnoreCase(lecturer.getLecturerName())) {
                return true;
            }
        }
        return false;
    }
    public void removeMember(Lecturer lecturer) {
        committeeMembers.removeIf(member -> member.getLecturerName().equalsIgnoreCase(lecturer.getLecturerName()));
    }
}
