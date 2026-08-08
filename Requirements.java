import java.text.SimpleDateFormat;
import java.util.Date;

public class Requirements
{
	static private int TaskID=0;
	private String TaskTitle;
	private String Description;
	private String CreationDate;
	private String DueDate;
	private String Status;
	DataBase s2;

	SimpleDateFormat date=new SimpleDateFormat("dd-MM-yyyy");

	void setId() { TaskID=TaskID+1;
	TaskID=TaskID;}

	void setTaskTitle(String TaskTitles) { TaskTitle=TaskTitles; }

	void setDescription(String Description) { this.Description=Description; }

	void setCreationDate(Date CreationDate) { this.CreationDate=date.format(CreationDate);}

	void setDueDate(String DueDate) { this.DueDate=DueDate; }

	void setStatus(String Status) { this.Status=Status; }

	int getId() { return TaskID; }

	String getTaskTitle() { return TaskTitle; }

	String getDescription() { return Description; }

	String getCreationDate() { return CreationDate; }

	String getDueDate() { return DueDate; }

	String getStatus() { return Status; }

	void Add()
	{
		TaskCategories s1=new TaskCategories(getId(),getTaskTitle(),getDescription(),getCreationDate(),getDueDate(),getStatus());
		s2=new DataBase(s1);
	}	
}