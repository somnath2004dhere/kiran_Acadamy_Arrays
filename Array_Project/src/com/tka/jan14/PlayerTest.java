package com.tka.jan14;

public class PlayerTest {

	
	public static void print(Player obj[]) {
		
        for(Player p:obj) {
			
			if(p.getRuns()>1000)
			System.out.println(p);
		}
		System.out.println("----------------------------------------");
		for(Player p:obj) {
			
			if(p.getpName().startsWith("M"))
				System.out.println(p);
		}
		
	}
	
	public static void main(String[] args) {
		
		int size=11;
		Player rcb[]=new Player[size];
		
		
		rcb[0]  = new Player(18, "Virat Kohli", 6767, 0, "RCB");
		rcb[1]  = new Player(17, "Faf du Plessis", 4133, 0, "RCB");
		rcb[2]  = new Player(01, "Rajat Patidar", 1200, 0, "RCB");
		rcb[3]  = new Player(32, "Glenn Maxwell", 2771, 37, "RCB");
		rcb[4]  = new Player(19, "Dinesh Karthik", 4516, 0, "RCB");
		rcb[5]  = new Player(05, "Mahipal Lomror", 600, 0, "RCB");
		rcb[6]  = new Player(25, "Shahbaz Ahmed", 500, 15, "RCB");
		rcb[7]  = new Player(96, "Wanindu Hasaranga", 200, 50, "RCB");
		rcb[8]  = new Player(13, "Mohammed Siraj", 100, 78, "RCB");
		rcb[9]  = new Player(31, "Harshal Patel", 300, 105, "RCB");
		rcb[10] = new Player(21, "Josh Hazlewood", 150, 90, "RCB");
		
		print(rcb);
		
		
		
		System.out.println("------------------------------------Punjab Kings (PBKS)---------------------------------");
		
		
		Player[] pbks = new Player[11];

		pbks[0]  = new Player(10, "Shikhar Dhawan", 6617, 0, "PBKS");
		pbks[1]  = new Player(25, "Jonny Bairstow", 2770, 0, "PBKS");
		pbks[2]  = new Player(27, "Prabhsimran Singh", 1000, 0, "PBKS");
		pbks[3]  = new Player(96, "Liam Livingstone", 2000, 30, "PBKS");
		pbks[4]  = new Player(23, "Jitesh Sharma", 900, 0, "PBKS");
		pbks[5]  = new Player(3, "Shahrukh Khan", 700, 0, "PBKS");
		pbks[6]  = new Player(14, "Sam Curran", 1200, 60, "PBKS");
		pbks[7]  = new Player(18, "Harpreet Brar", 400, 35, "PBKS");
		pbks[8]  = new Player(42, "Kagiso Rabada", 200, 110, "PBKS");
		pbks[9]  = new Player(12, "Arshdeep Singh", 150, 85, "PBKS");
		pbks[10] = new Player(55, "Rahul Chahar", 300, 75, "PBKS");

		print(pbks);
		
		System.out.println("------------------------------------Mumbai Indians (MI)---------------------------------");
		
		
		Player[] mi = new Player[11];

		mi[0]  = new Player(45, "Rohit Sharma", 6211, 0, "MI");
		mi[1]  = new Player(63, "Ishan Kishan", 2500, 0, "MI");
		mi[2]  = new Player(77, "Suryakumar Yadav", 3249, 0, "MI");
		mi[3]  = new Player(33, "Tilak Varma", 1200, 0, "MI");
		mi[4]  = new Player(24, "Tim David", 900, 0, "MI");
		mi[5]  = new Player(93, "Hardik Pandya", 2300, 53, "MI");
		mi[6]  = new Player(23, "Piyush Chawla", 600, 179, "MI");
		mi[7]  = new Player(99, "Jasprit Bumrah", 100, 165, "MI");
		mi[8]  = new Player(44, "Jason Behrendorff", 80, 45, "MI");
		mi[9]  = new Player(20, "Akash Madhwal", 50, 25, "MI");
		mi[10] = new Player(4, "Dewald Brevis", 700, 0, "MI");

		print(mi);
		
		
		System.out.println("------------------------------------Gujarat Titans (GT)---------------------------------");
		
		Player[] gt = new Player[11];

		gt[0]  = new Player(33, "Shubman Gill", 3216, 0, "GT");
		gt[1]  = new Player(23, "Sai Sudharsan", 1400, 0, "GT");
		gt[2]  = new Player(7, "Wriddhiman Saha", 2700, 0, "GT");
		gt[3]  = new Player(17, "David Miller", 2714, 0, "GT");
		gt[4]  = new Player(13, "Rahul Tewatia", 1200, 32, "GT");
		gt[5]  = new Player(8, "Vijay Shankar", 1900, 9, "GT");
		gt[6]  = new Player(93, "Rashid Khan", 400, 139, "GT");
		gt[7]  = new Player(11, "Mohammed Shami", 100, 127, "GT");
		gt[8]  = new Player(3, "Noor Ahmad", 50, 45, "GT");
		gt[9]  = new Player(19, "Mohit Sharma", 200, 124, "GT");
		gt[10] = new Player(24, "Joshua Little", 80, 45, "GT");


		print(gt);
	}
}
