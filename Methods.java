import java.util.Scanner;
import java.util.Date;
public class Methods
{
	static short count_Task;
	Scanner io=new Scanner(System.in);
	Requirements set = new Requirements();
	DataBase dataBase =new DataBase();

//Add information
	void AddTask()
	{
		count_Task++;
		// System.out.print("Enter Task Id: ");
        set.setId();
        // io.nextLine();

        System.out.print("Enter Task Title: ");
        set.setTaskTitle(io.nextLine());

        System.out.print("Enter Description: ");
        set.setDescription(io.nextLine());

        // System.out.print("Creation Date: ");
        set.setCreationDate(new Date());

        System.out.print("Enter Due Date: ");
        set.setDueDate(io.nextLine());

        // System.out.print("Enter Status: ");
        set.setStatus("Pending");

		Processing.Processing();

// value passing to database

        set.Add();	
	}

/*To display All Data in the given Array  */

	void ViewAllTasks()
	{
			Processing.Processing(); 		//prosessing tag

			if(dataBase.data[0]==null)
			{
				System.out.println("DataBase is Empty");
				return;
			}
			else
			{
				for(int j = 0; j < count_Task; j++)
    			{
        			TaskCategories y = dataBase.data[j];
        			if(dataBase.data[j]!=null)
        			{
        				System.out.println("-----------------------------");
						System.out.println("Task :"+(j+1));
				        System.out.println("TaskID       : " + y.TaskID);
	        			System.out.println("TaskTitle    : " + y.TaskTitle);
				        System.out.println("Description  : " + y.Description);
				        System.out.println("CreationDate : " + y.CreationDate);
				        System.out.println("DueDate      : " + y.DueDate);
				        System.out.println("Status       : " + y.Status);
				        System.out.println("-----------------------------");
        			}
        			else
        			{
        				return;		
        			}
    			}
    			// return;
			}
		}

/* To Search the data in the given Array object */

	void SearchTask(int id)
	{	
		try
		{
			Processing.Processing(); //prosessing tag

			for(TaskCategories x:dataBase.data)
			{
				if(x.TaskID==id)
				{
					System.out.println("-----------------------------");
			        System.out.println("TaskID       : " + x.TaskID);
	    			System.out.println("TaskTitle    : " + x.TaskTitle);
			        System.out.println("Description  : " + x.Description);
			        System.out.println("CreationDate : " + x.CreationDate);
			        System.out.println("DueDate      : " + x.DueDate);
			        System.out.println("Status       : " + x.Status);
			        System.out.println("-----------------------------");
					return;
				}	
			}
					
		}
		catch(NullPointerException e)
		{
			try
			{
				throw new DataNotFoundException("Wrong Info.");
			}
			catch(DataNotFoundException err)
			{
				System.err.println(err.getMessage());
			}
		}
	}

// To update the data

	void UpdateTask(int id)
	{
		for(int i=0;i<count_Task;i++)
		{
			if(dataBase.data[i].TaskID==id)
			{
				System.out.print("Enter Task Title: ");
				dataBase.data[i].TaskTitle=io.nextLine();

        		System.out.print("Enter Description: ");
        		dataBase.data[i].Description=io.nextLine();
			}
			else
			{
				System.out.println("Wrong info..");
			}
		}

		Processing.Processing(); //prosessing tag
	}

// To complete the Task
	void CompleteTask(int id)
	{
		try
		{
			Processing.Processing(); //prosessing tag

			for(int j=0;j<dataBase.data.length;j++)
			{
				if(dataBase.data[j].TaskID==id)
				{
					if(dataBase.data[j].Status !="Complited")
					{
						dataBase.data[j].Status="Complited";
						System.out.println("Complited");
						return;	
					}
					else
					{
						System.out.println("Task Already Complited");
						return;
					}
				}
			}
		}
		catch(Exception e)
		{
			try
			{
				throw new DataNotFoundException("Mismatch the Id Check Your Id...");
			}
			catch(DataNotFoundException err)
			{
				System.err.println(err.getMessage());
			}
		}
	}

// Delete the task based on the Id

	void DeleteTask(int id)
	{
		try
		{
			Processing.Processing(); 		//prosessing tag

			for(int i=id-1;i<count_Task;i++)
			{
				if(dataBase.data[i].TaskID==id)
				{
					dataBase.data[i]=dataBase.data[i+1];
				}
				else if (dataBase.data[i]!=null)
				{
					dataBase.data[i]=dataBase.data[i+1];
				}
				else
				{
					count_Task--;
				}
			}
		}
		catch(NullPointerException e)
		{
			try
			{
				throw new DataNotFoundException("DataNotFound Try Again....");
			}
			catch(DataNotFoundException err)
			{
				System.out.println(err.getMessage());
			}
		}
		
	}

//To display total count tasks

	int DisplayTotalTasks() { return count_Task; }

}

// custom Exception

class DataNotFoundException extends Exception
{
	DataNotFoundException(String err)
	{
		super(err);
	}
}