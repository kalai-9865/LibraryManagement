public class Member
{
	private int memberId;
	private String memberName;
	private int maxBooksAllowed;
	
	public Member(int memberId,String memberName,int maxBooksAllowed)
	{
		this.memberId=memberId;
		this.memberName=memberName;
		this.maxBooksAllowed=maxBooksAllowed;
	}
	
	public void setMemberId(int memberId)
	{
		this.memberId=memberId;
	}
	public void setMemberName(String memberName)
	{
		this.memberName=memberName;
	}
	public void setMaxBooksAllowed(int maxBooksAllowed)
	{
		this.maxBooksAllowed=maxBooksAllowed;
	}
	
	
	public int getMemberId()
	{
		return memberId;
	}
	public String getMemberName()
	{
		return memberName;
	}
	public int getMaxBooksAllowed()
	{
	   return maxBooksAllowed;
	}
	
}



