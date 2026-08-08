import java.util.Scanner;

public class TaskManage
{
	Scanner io=new Scanner(System.in);
	DataBase data=new DataBase();
	Methods method=new Methods();

	int task;
	TaskManage(int x)
	{
		task=x;
		manage();
	}

	void manage()
	{
		switch(task) 
		{
		case 1:
			if(data.size()>method.count_Task)
			{
				method.AddTask();
				break;
			}
			else
			{
				System.out.println("DataBase Full");
				break;
			}

		case 2:
			method.ViewAllTasks();
			break;
		case 3:
			System.out.print("Enter your Search Id :");
			// data.SearchTask();
			method.SearchTask(io.nextInt());
			break;
		case 4:
			System.out.print("Enter your Updating Id :");
			method.UpdateTask(io.nextInt());
			break;
		case 5:
			System.out.print("Enter your Complited Id :");
			// data.CompleteTask();
			method.CompleteTask(io.nextInt());
			break;
		case 6:
			System.out.print("Enter your Deleting Id :");
			method.DeleteTask(io.nextInt());
			break;
		case 7:
			System.out.println("Total Tasks :"+method.DisplayTotalTasks());
			break;
			
		default :
			break;
		}
	}
}