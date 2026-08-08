public class DataBase
{
	static int i;
	static TaskCategories data[]=new TaskCategories[100];

	DataBase(){}

	int size(){	return data.length; }

	DataBase(TaskCategories Obj)
	{
		if(i < data.length)
		{
    		data[i] = Obj;
    		i++;
		}
		else
    		System.out.println("Database is Full");
	}
}