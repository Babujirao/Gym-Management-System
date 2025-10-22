package Modal;

public class Member {

	private int id;
	private String name;
	private String plan;
	private Double fee;
	private String joiningDate;

	public Member() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Member(int id, String name, String plan, Double fee, String joiningDate) {
		super();
		this.id = id;
		this.name = name;
		this.plan = plan;
		this.fee = fee;
		this.joiningDate = joiningDate;
	}

	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	public Double getFee() {
		return fee;
	}

	public void setFee(Double fee) {
		this.fee = fee;
	}

	public String getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(String joiningDate) {
		this.joiningDate = joiningDate;
	}
	@Override
	public String toString() {
		return "Member [id=" + id + ", name=" + name + ", plan=" + plan + ", fee=" + fee + ", joiningDate="
				+ joiningDate + "]";
	}


}
