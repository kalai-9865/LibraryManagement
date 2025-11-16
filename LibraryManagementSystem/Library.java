import java.util.Scanner;
public class Library
{
	
	Book1[] books=new Book1[100];
	Member[] members=new Member[50];
	int bookcount=0;
	int membercount=0;
	Scanner a=new Scanner(System.in);
	
    public void addBook() 
	{
		System.out.print("ENTER A BOOK ID                  :");
		int bookId=a.nextInt();
		System.out.print("ENTER A BOOK TITLE               :");
		String title=a.next();
		System.out.print("ENTER A AUTHOR OF BOOK           :");
		String authorName=a.next();
		System.out.print("ENTER A CATEGORY OF BOOK         :");
		String category=a.next();
		System.out.print("ENTER A TOTAL AVAILABLE OF BOOK  :");
		int totalAvailable=a.nextInt();
		
		books[bookcount++]=new Book1(bookId,title,authorName,category,totalAvailable);
		System.out.println();
		System.out.println("ADD A BOOK SUCCESSFULLY !..");
		System.out.println();
	}
	
	public void showBookDetails() 
	{
		for(int i=0;i<bookcount;i++)
		{
			System.out.println();	
			Book1 b=books[i];
			System.out.println("BOOK ID        : "+b.getBookId());
			System.out.println("BOOK TITLE     : "+b.getBookTitle());
			System.out.println("AUTHOR OF BOOK : "+b.getAuthorName());
			System.out.println("BOOK CATEGORY  : "+b.getCategoryOfBook());
			System.out.println("AVAILABLE BOOK : "+b.getAvailableOfBook());
			
		}
	}
	
	public void addMembers()
	{
		System.out.print("ENTER A MEMBER ID             : ");
		int memberId=a.nextInt();
		System.out.print("ENTER A MEMBER NAME           : ");
		String memberName=a.next();
		System.out.print("ENTER A MAXIMUM BOOK ALLOWED  : ");
		int maxBooksAllowed=a.nextInt();
		System.out.println();
	
		members[membercount++]=new Member(memberId,memberName,maxBooksAllowed);
		System.out.println();
		System.out.println("ADD A MEMBER SUCCESSFULLY !..");
		System.out.println();
		
	}
	
	public void showMembers()
	{
		for(int i=0;i<membercount;i++)
		{
			System.out.println();
			Member m=members[i];
			System.out.println("MEMBER ID                        : "+m.getMemberId());
			System.out.println("MEMBER NAME                      : "+m.getMemberName());
			System.out.println("1 MEMBER IN MAXIMUM BOOK ALLOWED : "+m.getMaxBooksAllowed());
		}
	}
	
	public void lendBook()
	{
	System.out.println("MEMBERS DETAILS : "); 
 	showMembers();
	System.out.println();
	System.out.println("BOOKS DETAILS   : "); 
	showBookDetails(); 
	
	System.out.println(); 
    System.out.print("ENTER MEMBER ID : ");
    int memberId=a.nextInt();
    System.out.print("ENTER BOOK ID   : ");
    int bookId=a.nextInt();
	boolean found=false;

    for(int i=0;i<membercount;i++) 
	   {
        if(members[i].getMemberId()==memberId) 
	     {
			System.out.println();
            System.out.println("BOOK ISSUE TO : " + members[i].getMemberName());
			found=true;
            for(int j=0;j<bookcount;j++) 
	         {
                if (books[j].getBookId()==bookId)
	            {
                  if (books[j].getAvailableOfBook()>0)
	              {
                   books[j].setAvailableOfBook(books[j].getAvailableOfBook()- 1);
	               break;
                   }
	             }
                }
              }
         }
		 if(!found)
			{ 
            System.out.println("MEMBER NOT AVAILABLE !");
			}
     }


    public void returnBook() 
	{
	System.out.println("MEMBERS DETAILS : "); 
 	showMembers();
	System.out.println();
	System.out.println("BOOKS DETAILS   : "); 
	showBookDetails();
	
	System.out.println(); 	
    System.out.print("ENTER MEMBER ID : ");
    int memberId=a.nextInt();
    System.out.print("ENTER BOOK ID   : ");
    int bookId=a.nextInt();
	boolean find=false;

     for (int i=0;i<membercount;i++)
		{
        if (members[i].getMemberId()==memberId) 
		{
			System.out.println();
			System.out.println("BOOK RETURN BY   : " + members[i].getMemberName());
			find=true;
			
            for (int j=0;j<bookcount;j++) 
			{
                if (books[j].getBookId()==bookId) 
				{
                    books[j].setAvailableOfBook(books[j].getAvailableOfBook()+1);
                    break;
                }
            }
        }	
    }
	if(!find)
	{
	System.out.println();	
    System.out.println("MEMBER (OR) BOOK NOT FOUND !");
	}
   }

		
  }
