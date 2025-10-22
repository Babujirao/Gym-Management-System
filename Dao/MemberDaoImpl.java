package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Exception.MemberNotFoundException;
import Modal.Member;
import Util.DBConnectionUtil;

public class MemberDaoImpl implements MemberDao {

	@Override
	public void save(Member member) {
		String sql = "INSERT INTO member(id,name,plan,fee,joiningDate) VALUES (?,?,?,?,?)";
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, member.getId());
			ps.setString(2, member.getName());
			ps.setString(3, member.getPlan());
			ps.setDouble(4, member.getFee());
			ps.setString(5, member.getJoiningDate());
			ps.executeUpdate();
			System.out.println("saved successfully : " + member);

		} catch (SQLException e) {
			System.out.println("save failed : " + e.getMessage());
		}

	}

	@Override
	public List<Member> findAll() {
		String sql = "select*from Member";
		List<Member> emp = new ArrayList<>();
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				emp.add(new Member(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getString(5)));
			}
		} catch (SQLException e) {
			System.out.println("fetch all records failed : " + e.getMessage());
		}
		return emp;
	}

	@Override
	public Member findByAll(int id) throws MemberNotFoundException {
		String sql = "select*from Member where id=?";
		Member em = null;
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				em = new Member(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getString(5));
			} else {
				throw new MemberNotFoundException("Employee with ID " + id + " not found.");
			}
		} catch (SQLException e) {
			System.out.println("DataBase Error : " + e.getMessage());
		}
		return em;
	}

	@Override
	public void update(Member member) throws MemberNotFoundException {
		String sql="update Member set name=?,plan=?,fee =? where id=?";
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1,member.getName());
			ps.setString(2,member.getPlan());
			ps.setDouble(3,member.getId());
			int rows=ps.executeUpdate();
			if(rows==0) {
				throw new MemberNotFoundException("id not found update : "+member.getId());
			}else {
				System.out.println("updated : "+member);
			}
			
			
		}catch(SQLException e) {
			System.out.println("Updation failed  : " + e.getMessage());
		}

	}

	@Override
	public void deleteId(int id) throws MemberNotFoundException {
		String sql="delete from Member where id=?";
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setInt(1,id);
			int rows=ps.executeUpdate();
			if(rows==0) {
				throw new MemberNotFoundException("id not found delate : "+id);
			}else {
				System.out.println("updated : "+ id);
			}
			
			
		}catch(SQLException e) {
			System.out.println("delation failed  : " + e.getMessage());
		}

	}

}
