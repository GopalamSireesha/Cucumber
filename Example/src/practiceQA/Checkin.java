//package practiceQA;
//
//public class Checkin {
//	>>>> InvalidAttendeeException...
//	 
//	public class InvalidAttendeeException  extends Exception
//	{
//		public InvalidAttendeeException(String message) {
//			super(message);
//		}
//	}
//	 
//	>>>>> Attendee...
//	 
//	public class Attendee 
//	{
//		private String attendeeId;
//		private String role;
//		private String checkIn;
//		private int tickets;
//	  public Attendee() {}
//		  public Attendee(String attendeeId, String role, String checkIn, int tickets)
//		  {
//			  this.attendeeId = attendeeId;
//			  this.role = role;
//			  this.checkIn = checkIn;
//			  this.tickets = tickets;
//		  }
//		  public Attendee verifyAttendeeDetails(String attendeeDetails) throws InvalidAttendeeException
//		  {
//			  String parts[] = attendeeDetails.split(":");
//			  String attendeeId = parts[0];
//			  if(parts.length!= 4)
//			  {
//				  throw new InvalidAttendeeException("Invalid attendee details");
//			  }
//			  if(!(attendeeId.matches("ATT-\\d{5}")))
//	          {
//	        	  throw new InvalidAttendeeException("Invalid attendee details");
//	          }
//	         String role = parts[1];
//	         if(!(role.equalsIgnoreCase("Speaker") || role.equalsIgnoreCase("Participant") 
//	        	|| role.equalsIgnoreCase("Organizer"))) 
//	         { 
//	        	 throw new InvalidAttendeeException("Invalid attendee details");
//	         }
//	         try {
//	        	 int tickets = Integer.parseInt(parts[3]);
//	        	 if(tickets<=0) {
//	        		 throw new InvalidAttendeeException("Invalid Attendee details");
//	        	 }
//	         }
//	         catch(NumberFormatException e) {
//	        	 throw new InvalidAttendeeException("Invalid attendee details");
//	         }
//	         return new Attendee(attendeeId,role,checkIn,tickets);
//		  }
//	      public String getAttendeeId() 
//	      {
//	    	  return attendeeId;
//	      }
//	      public void setAttendeeId(String attendeeId)
//	      {
//	    	  this.attendeeId = attendeeId;
//	      }
//	      public String getRole()
//	      { 
//	    	  return role;
//	      }
//	      public void setRole(String role)
//	      {
//	    	  this.role = role;
//	      }
//	      public String getCheckIn()
//	      {
//	    	  return checkIn;
//	      }
//	      public void setCheckIn(String checkIn)
//	      {
//	    	  this.checkIn = checkIn;
//	      }
//	      public int getTickets()
//	      {
//	    	  return tickets;
//	      }
//	      public void setTickets(int tickets)
//	      {
//	    	  this.tickets = tickets;
//	      }
//	  }
//	 
//	>>>>UserInterface
//	 
//	import java.util.Scanner;
//	public class AttendeeUser 
//	{
//		public static void main(String[] args) 
//		{
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter attendee details");
//			String input = sc.nextLine();
//			Attendee attendee = new Attendee();
//			try {
//				Attendee result = attendee.verifyAttendeeDetails(input);
//				System.out.println("Attendee details are valid");
//				System.out.println("Attendee Id: " + result.getAttendeeId());
//				System.out.println("Role: " + result.getRole());
//				System.out.println("Check-In:" + result.getCheckIn());
//				System.out.println("Tickets:" + result.getTickets());			
//			}
//			catch(InvalidAttendeeException e)
//			{
//				System.out.println(e.getMessage());
//			}
//		}
//	}
//	 
//
//}
