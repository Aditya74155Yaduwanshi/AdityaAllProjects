
public class throwHandle_class extends RuntimeException  {  // if dont extends RuntimeException
		                                                  // then show error in catch part .
		private String message;
		public throwHandle_class(String message)
		{
				this.message=message;
		}
		
		
		public String adimessage()
		{
				return message;
		}
		
}
