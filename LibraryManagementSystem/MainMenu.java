import java.util.Scanner;
public class MainMenu
{
	public static void main(String args[])
	{
	
	Scanner a=new Scanner(System.in);
	
	Library li=new Library();
	
	boolean proceed=true;
	do
	{
		    System.out.println("");
		    System.out.println("WELL COME OUR LIBRARY!");
		    System.out.println("");
		    System.out.println("!Library Menu!....");
			System.out.println("===================");
			System.out.println("");
            System.out.println("1. ADD BOOK     :");
            System.out.println("2. SHOW BOOKS   :");
            System.out.println("3. ADD MEMBER   :");
            System.out.println("4. SHOW MEMBERS :");
            System.out.println("5. lEND BOOKS  :");
            System.out.println("6. RETURN BOOKS :");
            System.out.println("7. EXIT         :");
			System.out.println("");
            System.out.print("Enter your choice: ");
			int ch=a.nextInt();
			System.out.println("");
			
			switch(ch)
			{
				case 1:
				System.out.println(" ADD BOOKS !");
				System.out.println();
				li.addBook();
				break;
				
				case 2:
				System.out.println(" SHOW BOOKS !");
				System.out.println();
				li.showBookDetails(); 
				break;
				
				case 3:
				System.out.println(" ADD MEMBER !");
				System.out.println();
				li.addMembers();
				break;
				
				case 4:
				System.out.println(" SHOW MEMBERS !");
				System.out.println();
				li.showMembers();
				break;
				
				case 5:
				System.out.println(" Lend BOOKS !");
				System.out.println();
				li.lendBook();
				break;
				
				case 6:
				System.out.println(" RETURN BOOKS !");
				System.out.println();
				li.returnBook();
				break;
				
				case 7:
				System.out.println(" EXIT !");
				proceed=false;
				break;
				
			} 
	}
	while(proceed);
   }
}