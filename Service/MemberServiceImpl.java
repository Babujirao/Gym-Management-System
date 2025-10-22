package Service;

import java.util.List;

import Dao.MemberDao;
import Dao.MemberDaoImpl;
import Exception.MemberNotFoundException;
import Modal.Member;

public class MemberServiceImpl implements MemberService {

	MemberDao md=new MemberDaoImpl();
	public void addMember(Member Emp) {
		md.save(Emp);
		
	}

	@Override
	public List<Member> getAllMembers() {
		
		return md.findAll();
	}

	@Override
	public Member getMemberById(int id) throws MemberNotFoundException {
		
		return md.findByAll(id);
	}

	@Override
	public void updateMember(Member member) throws MemberNotFoundException {
		md.update(member);
		
	}

	@Override
	public void deleteMemberById(int id) throws MemberNotFoundException {
		md.deleteId(id);
	}


}
