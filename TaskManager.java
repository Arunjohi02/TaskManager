import java.util.Scanner;

public class TaskManager
{
	public static void main(String args[])
	{
		Scanner io=new Scanner(System.in);
		int userValue=0;

		System.out.println("============== TASK MANAGER ==============");

		System.out.print(
				"-------------------------\n"+
				"| 1. Add Task            |\n"+
				"| 2. View All Tasks      |\n"+
				"| 3. Search Task         |\n"+
				"| 4. Update Task         |\n"+
				"| 5. Complete Task       |\n"+
				"| 6. Delete Task         |\n"+
				"| 7. Display Total Tasks |\n"+
				"| 8. Exit                |\n"+
				"-------------------------\n" 
			);	 
		while(true)
		{
			System.out.print("Enter your choice:");
			userValue=io.nextInt();
			TaskManage task =new TaskManage(userValue);

			if(userValue==8)
			{
				System.out.println("\nThank for Your Attenting");
				return;
			}
		}

	}
}