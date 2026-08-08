public class Processing{
	static void Processing()
	{
		try
		{
			System.out.print("Processing");
			for(int i=0;i<3;i++)
			{
				Thread.sleep(500);
				System.out.print(".");
			}
			System.out.println();
		}
		catch(Exception e){}
		finally{System.out.println("Complited..\n");}
	}
}