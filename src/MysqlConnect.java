
import java.sql.*;
import java.util.Date;
import java.time.*;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeParseException;

public class MysqlConnect{
public static void main(String[] args) throws SQLException {
	System.out.println("MySQL Connect Example");
	Connection conn = null;
	String url = "jdbc:mysql://localhost:3306/";
	String dbName = "rent_a_car";
	String driver = "com.mysql.jdbc.Driver";
	String userName = "root"; 
	String password = "";

	try{
		Class.forName(driver).newInstance();
		conn = DriverManager.getConnection(url+dbName,userName,password);
		System.out.println("Connected to database");
	}catch(Exception e) {
		e.printStackTrace();
	
	} 
	
	Scanner scanner = new Scanner(System.in);
	
	int ans, ans2;


	String carid, type, conventional, fuel_type, city;
	int seats, doors;
	float rental_price_per_day;
	
	String customerid, first_name, last_name, email, license_number, mobile_phone, home_phone;
	
	String reservationid, pickuplocation, returnlocation, customer_customerid, customer_license_number, car_carid, car_type;
	float totalprice;
	
	String pickupdateInput, returndateInput, pickuptimeInput, returntimeInput;
	
	LocalDate pickupdate, returndate;
	LocalTime pickuptime, returntime;
	

	
	System.out.println("------Welcome to rent a car!------\n");
	
	
	try {                                                                                                   //μερικές τιμές για τη βάση
		Statement st1 = conn.createStatement();
		int car1 = st1.executeUpdate("INSERT INTO car VALUES('wer234','small',2,3,'yes','gas',210,'nikaia')");
		int car2 = st1.executeUpdate("INSERT INTO car VALUES('aei1234','medium',4,5,'no','gas',280,'xalandri')");
		System.out.println("1 row affected");
		int customer1 = st1.executeUpdate("INSERT INTO customer VALUES('cust1','Giorgos','Pappas','GPappas@','au875','6988888888','2100000000')");
		int customer2 = st1.executeUpdate("INSERT INTO customer VALUES('cust2','Giannis','Papadopoulos','GPapado@','aot554','69364646','2134948848')");
		System.out.println("1 row affected");
		int reservation1 = st1.executeUpdate("INSERT INTO reservation VALUES('r1','2024-07-20','12:30','nikaia','2024-08-01','11:00','nikaia',2730,'cust1','au875','wer234')");
		int reservation2 = st1.executeUpdate("INSERT INTO reservation VALUES('r2','2024-09-15','10:00','athens','2024-09-30','10:00','athens',4200,'cust2','aot554','aei1234')");
		System.out.println("1 row affected");
		//System.out.println("1 row affected");

	}catch(SQLException s){
	 System.out.println("SQL statement is not executed!");
	 }
	
	do {
	
	
		System.out.println("\nMenu\n");                   //αρχικό μενού της εφαρμογής                       
		System.out.println("\nChoose what you would like to do:\n1. Insert information\n2. Update Information\n3. Display information\n4. Delete information\n5. Exit");
		System.out.println("\nEnter: ");
		do { 
			ans = scanner.nextInt();
			System.out.println("\n");
		
			if((ans!=1) && (ans!=2) && (ans!=3) && (ans!=4) && (ans!=5)) {
				System.out.println("\nYou have to choose between 1,2,3,4 or 5 to continue. Please try again:\n");	
			}
				System.out.println("\n");
	
	}while((ans!=1) && (ans!=2) && (ans!=3) && (ans!=4) && (ans!=5));
	
		
	
	if(ans==1) {
		
		do {
		
			do {                                                             //μενού για την εκχώρηση τιμών στη βάση 
				System.out.println("\nInsert information here.\n");
				System.out.println("\n1. Insert car information\n2. Insert customer information\n3. Insert reservation\n4. Exit");
				ans2=scanner.nextInt();
		
			}while((ans2!=1) && (ans2!=2) && (ans2!=3) && (ans2!=4));
		
			if(ans2==1) {
		
				try {
			
					System.out.println("\n~Insert car information~\n");
					System.out.println("\nPlease fill in the blanks:\n");
					System.out.println("Insert Car ID: ");
					carid=scanner.next();
					System.out.println("\nInsert type: ");
					type=scanner.next();
					System.out.println("\nInsert Number of seats: ");
					seats=scanner.nextInt();
					System.out.println("\nInsert Number of doors: ");
					doors=scanner.nextInt();
					System.out.println("\nInsert Conventional (yes or no): ");
					conventional=scanner.next();
					System.out.println("\nInsert Fuel type: ");
					fuel_type=scanner.next();
					System.out.println("\nInsert Rental price per day: ");
					rental_price_per_day=scanner.nextFloat();
					System.out.println("\nInsert City: ");
					city=scanner.next();
		
					
					String insertSQL = "INSERT INTO car (carid, type, seats, doors, conventional, fuel_type,"
							+ " rental_price_per_day, city) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
					PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
					insertStmt.setString(1, carid);
					insertStmt.setString(2, type);
					insertStmt.setInt(3, seats);
            		insertStmt.setInt(4, doors);
            		insertStmt.setString(5, conventional);
            		insertStmt.setString(6, fuel_type);
            		insertStmt.setFloat(7, rental_price_per_day);
            		insertStmt.setString(8, city);
            		
            		int rowsInserted = insertStmt.executeUpdate();
            		if (rowsInserted > 0) {
                		System.out.println("1 row affected");
                	}
            
				
            		
				}catch(SQLException s){
				System.out.println("SQL statement is not executed!");
				}	
					
		}	
		
			
		else if(ans2==2) {
			
			try {
				System.out.println("\n~Insert customer information~\n");
				System.out.println("\nPlease fill in the blanks:\n");
				System.out.println("Insert Customer ID: ");
				customerid=scanner.next();
				System.out.println("\nInsert First Name: ");
				first_name=scanner.next();
				System.out.println("\nInsert Last Name: ");
				last_name=scanner.next();
				System.out.println("\nInsert E-mail: ");
				email=scanner.next();
				System.out.println("\nInsert License Number: ");
				license_number=scanner.next();
				System.out.println("\nInsert Mobile Phone: ");
				mobile_phone=scanner.next();
				System.out.println("\nInsert Home Phone: ");
				home_phone=scanner.next();
		
				
				String insertSQL = "INSERT INTO customer (customerid, first_name, last_name, email, "
						+ "license_number, mobile_phone, home_phone) VALUES (?, ?, ?, ?, ?, ?, ?)";
				PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
				insertStmt.setString(1, customerid);
				insertStmt.setString(2, first_name);
            	insertStmt.setString(3, last_name);
            	insertStmt.setString(4, email);
            	insertStmt.setString(5, license_number);
            	insertStmt.setString(6, mobile_phone);
            	insertStmt.setString(7, home_phone);

            	int rowsInserted = insertStmt.executeUpdate();
            	if (rowsInserted > 0) {
            		System.out.println("1 row affected");
            	}


			} catch (SQLException s) {
				System.out.println("SQL statement is not executed!");
				s.printStackTrace();
			}
		}
			
		else if(ans2==3) {	
			try {
				try {
					System.out.println("\n~Insert reservation~\n");
					System.out.println("\nPlease fill in the blanks:\n");
					System.out.println("Insert Reservation ID: ");
					reservationid=scanner.next();

					DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
					DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

					System.out.println("\nInsert Pickup Date (yyyy-MM-dd): ");
					pickupdateInput = scanner.next();
					System.out.println("\nInsert Pickup Time (HH:mm): ");
					pickuptimeInput = scanner.next();
					System.out.println("\nInsert Return Date (yyyy-MM-dd): ");
					returndateInput = scanner.next();
					System.out.println("\nInsert Return Time (HH:mm): ");
					returntimeInput = scanner.next();
					pickupdate = LocalDate.parse(pickupdateInput, dateFormatter);
					pickuptime = LocalTime.parse(pickuptimeInput, timeFormatter);
					returndate = LocalDate.parse(returndateInput, dateFormatter);
					returntime = LocalTime.parse(returntimeInput, timeFormatter);


					System.out.println("\nInsert Pickup Location: ");
					pickuplocation=scanner.next();
					System.out.println("\nInsert Return Location: ");
					returnlocation=scanner.next();
					System.out.println("\nInsert Total Price: ");
					totalprice=scanner.nextFloat();
					System.out.println("\nInsert Customer's ID: ");
					customer_customerid=scanner.next();
					System.out.println("\nInsert Customer's license number: ");
					customer_license_number=scanner.next();
					System.out.println("\nInsert Car's ID: ");
					car_carid=scanner.next();

					String insertSQL = "INSERT INTO reservation (reservationid, pickupdate, pickuptime, pickuplocation, returndate, returntime, "
							+ "returnlocation, totalprice, customer_customerid, customer_license_number, car_carid) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		            PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
		            insertStmt.setString(1, reservationid);
			        insertStmt.setDate(2, java.sql.Date.valueOf(pickupdate));
			        insertStmt.setTime(3, java.sql.Time.valueOf(pickuptime));
			        insertStmt.setString(4, pickuplocation);
			        insertStmt.setDate(5, java.sql.Date.valueOf(returndate));
			        insertStmt.setTime(6, java.sql.Time.valueOf(returntime));
			        insertStmt.setString(7, returnlocation);
			        insertStmt.setFloat(8, totalprice);
			        insertStmt.setString(9, customer_customerid);
			        insertStmt.setString(10, customer_license_number);
			        insertStmt.setString(11, car_carid);
      

			        int rowsInserted = insertStmt.executeUpdate();

		            if (rowsInserted > 0) {

		                System.out.println("1 row affected");

		            }

			    } catch (SQLException e) {

			        System.out.println("SQL statement is not executed!");
			        e.printStackTrace();
			    }

				
	        } catch (DateTimeParseException e) {

	            System.out.println("Invalid date or time format. Please use the correct format.");
	        }

		 }
		
		
		}while(ans2!=4);	           //εμφανίζεται το μενού εκχώρησης μέχρι να πατήσει ο χρήστης exit
	
	}		
	
	else if(ans==2) {       //μενού για το update του αυτοκινήτου, του πελάτη και της κράτησης
		
		do {
			do {
				System.out.println("\nInsert information here.\n");
				System.out.println("\n1. Update car information\n2. Update customer information\n3. Update reservation\n4. Exit");
				ans2=scanner.nextInt();
		
			}while((ans2!=1) && (ans2!=2) && (ans2!=3) && (ans2!=4));
		
		
			if(ans2==1) {
		
				try { 
				
					System.out.print("Enter your desired car id:\t\n");

					carid= scanner.next();
					
					
					String updateSQL = "UPDATE car SET carid= ?, type = ?, seats = ?, doors = ?, conventional = ?, fuel_type = ?,"
							+ " rental_price_per_day = ?, city = ? WHERE carid = '"+carid+"'";
					
					PreparedStatement updateStmt = conn.prepareStatement(updateSQL);
					System.out.println("\n~Update car information~\n");
					System.out.println("\nPlease fill in the blanks:\n");
					System.out.println("\nUpdate type: ");
					type=scanner.next();
					System.out.println("\nUpdate Number of Seats: ");
					seats=scanner.nextInt();
					System.out.println("\nUpdate Number of doors: ");
					doors=scanner.nextInt();
					System.out.println("\nUpdate conventional (yes or no): ");
					conventional=scanner.next();
					System.out.println("\nUpdate Fuel Type: ");
					fuel_type=scanner.next();
					System.out.println("\nUpdate Rental Price per Day: ");
					rental_price_per_day=scanner.nextFloat();
					System.out.println("\nUpdate City: ");
					city=scanner.next();
	            	updateStmt.setString(1, carid);
	            	updateStmt.setString(2, type);
	            	updateStmt.setInt(3, seats);
	            	updateStmt.setInt(4, doors);
	            	updateStmt.setString(5, conventional);
	            	updateStmt.setString(6, fuel_type);
	            	updateStmt.setFloat(7, rental_price_per_day);
	            	updateStmt.setString(8, city);
	            	

	            	int rowsUpdated = updateStmt.executeUpdate();
	            	if (rowsUpdated > 0) {
	            		System.out.println("Update successful");
	            	}
	            
				} catch (SQLException e) {
				     System.out.println("SQL statement is not executed!");
				     e.printStackTrace();
			    }	
			
			}
		

		
			else if(ans2==2) {
		     
				try {
					System.out.print("Enter your desired car id:\t\n");
					customerid= scanner.next();
					
					String updateSQL = "UPDATE customer SET customerid = ?, first_name = ?, last_name = ?, email = ?, license_number = ?,"
							+ " mobile_phone = ?, home_phone = ? WHERE customerid = "+customerid+"'";
					
					PreparedStatement updateStmt = conn.prepareStatement(updateSQL);
					System.out.println("\n~Update customer information~\n");
					System.out.println("\nPlease fill in the blanks:\n");
					System.out.println("\nUpdate First Name: ");
					first_name=scanner.next();
					System.out.println("\nUpdate Last Name: ");
					last_name=scanner.next();
					System.out.println("\nUpdate E-mail: ");
					email=scanner.next();
					System.out.println("\nUpdate License Number: ");
					license_number=scanner.next();
					System.out.println("\nUpdate Mobile Phone: ");
					mobile_phone=scanner.next();
					System.out.println("\nUpdate Home Phone: ");
					home_phone=scanner.next();
					updateStmt.setString(1, customerid);
					updateStmt.setString(2, first_name);
					updateStmt.setString(3, last_name);
					updateStmt.setString(4, email);
					updateStmt.setString(5, license_number);
					updateStmt.setString(6, mobile_phone);
					updateStmt.setString(7, home_phone);

					int rowsUpdated = updateStmt.executeUpdate();
					if (rowsUpdated > 0) {
						System.out.println("Update successful");
					}

				} catch (SQLException s) {
					System.out.println("SQL statement is not executed!");
					s.printStackTrace();
				}
		}
			
			
		else if(ans2==3) {
			
			try {
			
				try {
				
					System.out.print("Enter your desired car id:\t\n");
					car_carid= scanner.next();
					
					
					System.out.println("\n~Update reservation information~\n");
					System.out.println("\nPlease fill in the blanks:\n");
					System.out.println("Update reservation ID: ");
					reservationid=scanner.next();
					
					DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
					DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

					System.out.println("\nInsert Pickup Date (yyyy-MM-dd): ");
					pickupdateInput = scanner.next();
					System.out.println("\nInsert Pickup Time (HH:mm): ");
					pickuptimeInput = scanner.next();
					System.out.println("\nInsert Return Date (yyyy-MM-dd): ");
					returndateInput = scanner.next();
					System.out.println("\nInsert Return Time (HH:mm): ");
					returntimeInput = scanner.next();
					
					pickupdate = LocalDate.parse(pickupdateInput, dateFormatter);
					pickuptime = LocalTime.parse(pickuptimeInput, timeFormatter);

					returndate = LocalDate.parse(returndateInput, dateFormatter);
					returntime = LocalTime.parse(returntimeInput, timeFormatter);

					System.out.println("\nUpdate Pickup Location: ");
					pickuplocation=scanner.next();
					System.out.println("\nUpdate Return Location: ");
					returnlocation=scanner.next();
					System.out.println("\nUpdate Total Price: ");
					totalprice=scanner.nextFloat();
					System.out.println("\nUpdate Customer's ID: ");
					customer_customerid=scanner.next();
					System.out.println("\nUpdate Customer's license number: ");
					customer_license_number=scanner.next();
					System.out.println("\nUpdate Car's ID: ");
					car_carid=scanner.next();
					
					String updateSQL = "UPDATE reservation SET reservationid = ?, pickupdate = ?, pickuptime = ?, pickuplocation = ?, returndate = ?,"
							+ " returntime = ?, returnlocation = ?, totalprice = ?, customer_customerid = ?, customer_license_number = ? WHERE car_carid = ?";
					PreparedStatement updateStmt = conn.prepareStatement(updateSQL);
					updateStmt.setString(1, reservationid);
					updateStmt.setDate(2, java.sql.Date.valueOf(pickupdate));
		        	updateStmt.setTime(3, java.sql.Time.valueOf(pickuptime));
		        	updateStmt.setString(4, pickuplocation);
		        	updateStmt.setDate(5, java.sql.Date.valueOf(returndate));
		        	updateStmt.setTime(6, java.sql.Time.valueOf(returntime));
		        	updateStmt.setString(7, returnlocation);
		        	updateStmt.setFloat(8, totalprice);
		        	updateStmt.setString(9, customer_customerid);
		        	updateStmt.setString(10, customer_license_number);
		        	updateStmt.setString(11, car_carid);

	            	int rowsUpdated = updateStmt.executeUpdate();
	            	if (rowsUpdated > 0) {
	            		System.out.println("Update successful");
	            	}
		
			 } catch (SQLException s) {
			  	 System.out.println("SQL statement is not executed!");
			 }


	     } catch (DateTimeParseException e) {
	           System.out.println("Invalid date or time format. Please use the correct format.");
         }
		
		}
			
	}while(ans2!=4);           //εμφανίζεται το μενού update μέχρι να πατήσει ο χρήστης exit
		
  }		

	if(ans==3) {                                                                            
		
		do {
		                                                                         //μενού για τα αυτοκίνητα που διαθέτει η εταιρεία
		do {
			System.out.println("\n1. See all Cars \n2. See available Cars \n3. See unavailable Cars \n4. Exit");
			ans2=scanner.nextInt();
		}while((ans2!=1) && (ans2!=2) && (ans2!=3) && (ans2!=4));
		
		if(ans2==1) {
			String query1 = "select * from car";   //όλα τα αυτοκίνητα της εταιρείας
			Statement stmt1 = conn.createStatement();
			ResultSet res1 = stmt1.executeQuery(query1);
			
		
		    Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(query1);
			while (rs.next()) {
				carid = rs.getString("carid");
				type = rs.getString("type");
				seats = rs.getInt("seats");
				doors = rs.getInt("doors");
				conventional = rs.getString("conventional");
				fuel_type = rs.getString("fuel_type");
				rental_price_per_day = rs.getFloat("rental_price_per_day");
				city = rs.getString("city");
			        
				System.out.println(carid + ", " + type + ", " + seats +
			                  ", " + doors + ", " + conventional + ", " + fuel_type + ", " + rental_price_per_day + ", " + city);
		    }
			
		}
		else if(ans2==2) {                           //τα διαθέσιμα αυτοκίνητα 
			String query2 = "SELECT car.carid,car.type,car.seats,car.doors,car.conventional,car.fuel_type,car.rental_price_per_day,car.city FROM car LEFT JOIN reservation "
					+ "ON car.carid = reservation.car_carid WHERE (reservation.returndate IS NULL OR reservation.returndate<CURRENT_DATE "
					+ "OR (reservation.returndate=CURRENT_DATE AND reservation.returntime<CURRENT_TIME) OR reservation.pickupdate>CURRENT_DATE "
					+ "OR (reservation.pickupdate=CURRENT_DATE AND reservation.pickuptime>CURRENT_TIME));";
			Statement stmt2 = conn.createStatement();
			ResultSet res2 = stmt2.executeQuery(query2);
			
			
			
		    Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(query2);
			while (rs.next()) {
				carid = rs.getString("carid");
				type = rs.getString("type");
				seats = rs.getInt("seats");
				doors = rs.getInt("doors");
				conventional = rs.getString("conventional");
				fuel_type = rs.getString("fuel_type");
				rental_price_per_day = rs.getFloat("rental_price_per_day");
				city = rs.getString("city");
			        
				System.out.println(carid + ", " + type + ", " + seats +
			                  ", " + doors + ", " + conventional + ", " + fuel_type + ", " + rental_price_per_day + ", " + city);
			   
			}
			
		}
		else if(ans2==3) {                          //τα μη διαθέσιμα αυτοκίνητα
			String query3 = "SELECT car.carid,car.type,car.seats,car.doors,car.conventional,car.fuel_type,car.rental_price_per_day,car.city FROM car LEFT JOIN "
					+ "reservation ON car.carid = reservation.car_carid WHERE !(reservation.reservationid IS NULL) AND (reservation.pickupdate<=CURRENT_DATE "
					+ "AND reservation.returndate>=CURRENT_DATE OR (reservation.returndate=CURRENT_DATE AND reservation.returntime>=  CURRENT_TIME));";
			Statement stmt3 = conn.createStatement();
			ResultSet res3 = stmt3.executeQuery(query3); 
			
			
		    Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(query3);
			while (rs.next()) {
				carid = rs.getString("carid");
				type = rs.getString("type");
				seats = rs.getInt("seats");
				doors = rs.getInt("doors");
				conventional = rs.getString("conventional");
				fuel_type = rs.getString("fuel_type");
				rental_price_per_day = rs.getFloat("rental_price_per_day");
				city = rs.getString("city");
			        
				System.out.println(carid + ", " + type + ", " + seats +
			                  ", " + doors + ", " + conventional + ", " + fuel_type + ", " + rental_price_per_day + ", " + city);
			   
			}
	
		}
		
		}while(ans2!=4);           //εμφανίζεται το αρχικό μενού μέχρι να πατήσει ο χρήστης exit
	}
	
	else if(ans==4) {

        do {
                                                                         //μενού για τη διαγραφή στοιχείων
			do{ 

				System.out.print("\n 1. Delete reservation \n 2. Delete car information \n 3. Delete customer information \n 4. Exit\n");
				System.out.println("Warning! If you want to delete car information or customer information you have to delete the "
						+ "reservation first (IF you have made a reservation).\n");

				System.out.print("Enter:\t");
				ans2 = scanner.nextInt();

				System.out.print("\n");

				if((ans2!=1) && (ans2 !=2 ) && (ans2!=3 ) && (ans2 !=4)) {
					System.out.print("\n You have to choose between 1,2 to continue or 3 to exit. Please try again:\n");
				}

		
			}while((ans2 !=1) && (ans2 !=2 ) && (ans2!=3 ) && (ans2!=4));


			if(ans2==1) {
				

				System.out.print("Enter the reservation you would like to delete:\t\n");
				reservationid= scanner.next();

				

				try {

					   Statement st = conn.createStatement();

					   int val = st.executeUpdate("DELETE FROM reservation WHERE reservationid = '"+reservationid+"'");

	                   System.out.println("Reservation deleted");

					

			    }catch(SQLException s){

				    System.out.println("SQL statement is not executed!");
			    }

			}
			else if(ans2==2) {
				
					
					System.out.print("Enter your desired id from the car you would like to delete:\t\n");

					carid= scanner.next();


					try {

						   Statement st = conn.createStatement();

						   int val = st.executeUpdate("DELETE FROM car WHERE carid = '"+carid+"'");

		                   System.out.println("Car deleted");

						

				    }catch(SQLException s){

					    System.out.println("SQL statement is not executed!");
				    }
					
					
				}
			else if(ans2==3) {
				
				System.out.print("Enter your desired id from the customer you would like to delete:\t\n");

				customerid= scanner.next();


				try {

					   Statement st = conn.createStatement();

					   int val = st.executeUpdate("DELETE FROM customerid WHERE customerid = '"+customerid+"'");

	                   System.out.println("CUstomer deleted");

					

			    }catch(SQLException s){

				    System.out.println("SQL statement is not executed!");
			    }
				
				
			}
			
			}while(ans2 != 4);      //εμφανίζεται το μενού διαγραφής μέχρι να πατήσει ο χρήστης exit

        }


  }while(ans!=5);   //εμφανίζεται το αρχικό μενού μέχρι να πατήσει ο χρήστης exit

}
}