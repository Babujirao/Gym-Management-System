package Dao;

import java.util.List;

import Exception.MemberNotFoundException;
import Modal.Member;

public interface MemberDao {
	
	void save(Member member);

	List<Member> findAll();

	Member findByAll(int id) throws MemberNotFoundException;

	void update(Member member) throws MemberNotFoundException;

	void deleteId(int id) throws MemberNotFoundException;
}
