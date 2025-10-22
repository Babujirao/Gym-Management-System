package Controller;

import java.util.List;
import java.util.Scanner;



import Exception.MemberNotFoundException;
import Modal.Member;
import Service.MemberService;
import Service.MemberServiceImpl;

public class GymApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n;
		MemberService es=new MemberServiceImpl();

		do {
			System.out.println("1. Add Member");
			System.out.println("2. Get All Members");
			System.out.println("3. Find Member By Id");
			System.out.println("4. Update Member");
			System.out.println("5. Delete Member By Id");
			System.out.println("6.Exit");
			System.out.println("Enter Your Choice :");
			 n=sc.nextInt();
			 if(n==6) {
				 System.out.println("Exited");
				 break;
			 }
			 switch(n) {
			 case 1:
				 System.out.println("Enter Member Id :");
				 int id=sc.nextInt();
				 sc.nextLine();
				 System.out.println("Enter Member Name :");
				 String name=sc.nextLine();
				 System.out.println("Enter Member plan :");
				 String plan=sc.nextLine();
				 System.out.println("Enter Member fee :");
				 double fee=sc.nextDouble();
				 System.out.println("Enter Member joiningDate : ");
				 String join=sc.next();
				 Member mem=new Member(id,name,plan,fee,join);
				 es.addMember(mem);
				 break;
			 case 2:
				 List<Member>membList=es.getAllMembers();
				 for(Member e:membList) {
					 System.out.println(e);
				 }
				 if(membList.size()==0) {
					 System.out.println("No Member In Data Base.");
				 }
				 break;

				 
			 case 3:
				 System.out.println("Enter the id of The Members to Find :");
				 int fid=sc.nextInt();
				 try {
					System.out.println(es.getMemberById(fid));
				} catch (MemberNotFoundException e1) {
					
					e1.printStackTrace();
				}
				break;
			 case 4:
				 System.out.println("Enter Member Id :");
				 int uid=sc.nextInt();
				 sc.nextLine();
				 System.out.println("Enter Member Name :");
				 String uname=sc.nextLine();
				 System.out.println("Enter Member plan :");
				 String uplan=sc.nextLine();
				 System.out.println("Enter Member fee :");
				 double ufee=sc.nextDouble();
				 System.out.println("Enter Member JoiningDate : ");
				 String ujoin=sc.nextLine();
				 Member uMemb=new Member(uid,uname,uplan,ufee,ujoin);
				 try {
					es.updateMember(uMemb);
				} catch (MemberNotFoundException e1) {
					
					e1.printStackTrace();
				}
				break;
				 
			 case 5:
				 System.out.println("Enter Member Id To delete :");
				 int did=sc.nextInt();
				 try {
					es.deleteMemberById(did);
				} catch (MemberNotFoundException e1) {
					
					e1.printStackTrace();
				}
				 
			 
			default:
				System.out.println("Enter Correct choice.");
				 
			 }
		}while(n!=6);
			
		sc.close();
		}

	}
		
