public class TaskCategories
{
	int TaskID;
	String TaskTitle;
	String Description;
	String CreationDate;
	String DueDate;
	String Status;

TaskCategories(int id,
               String taskTitle,
               String description,
               String creationDate,
               String dueDate,
               String status)
{
    this.TaskID=id;
    this.TaskTitle=taskTitle;
    this.Description=description;
    this.CreationDate=creationDate;
    this.DueDate=dueDate;
    this.Status=status;
}
}

