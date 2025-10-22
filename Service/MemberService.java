package Service;

import java.util.List;

import Exception.MemberNotFoundException;
import Modal.Member;


	public interface MemberService {
		
		void addMember(Member Emp);
		List<Member> getAllMembers();
		Member getMemberById(int id) throws MemberNotFoundException;
		void updateMember(Member member) throws MemberNotFoundException;
		void deleteMemberById(int id)throws MemberNotFoundException;
	}
