public class Book1
{
   private int bookId;
   private String title;
   private String authorName;
   private String category;
   private int totalAvailable;
   
 public Book1(int bookId,String title,String authorName,String category,int totalAvailable)
 {
	 this.bookId=bookId;
	 this.title=title;
	 this.authorName=authorName;
	 this.category=category;
	 this.totalAvailable=totalAvailable;
 }
 
 public void setBookId(int Id)
 {
	 this.bookId=bookId;
 }
 public void setBookTitle(String title)
 {
	 this.title=title;
 }
 public void setAuthorName(String authorName)
 {
	 this.authorName=authorName;
 }
 public void setCategoryOfBook(String category)
 {
	 this.category=category;
 }
 public void setAvailableOfBook(int totalAvailable)
 {
	 this.totalAvailable=totalAvailable;
 }

 public int getBookId()
 {
	 return bookId;
 }
 public String getBookTitle()
 {
	 return title;
 }
 public String getAuthorName()
 {
	 return authorName;
 }
 public String getCategoryOfBook()
 {
	 return category;
 }
 public int getAvailableOfBook()
 {
	 return totalAvailable;
 }
 
}