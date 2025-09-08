package ab56;

class MyClass

{
	 public String PublicVar = "Public Variable";
	 private String PrivateVar = "Private Variable";
	 protected String ProtectedVar = "Protected Variable";
	  String DefaultVar = "Default Variable";
	 
	 public void publicMethod()
	 {
	 	System.out.println("Public Method");
	 }
	  void defaultMethod()
	 {
	 	System.out.println("Default Method");
	 }
	 private void privateMethod()
	 {
	 	System.out.println("Private Method");
	 }
	 protected void protectedMethod()
	 {
	 	System.out.println("Protected Method");
	 }
}


public class AccessTest_At47 
{

	public static void main(String[] args) 
	{
		MyClass as = new MyClass();
		as.publicMethod();
		as.defaultMethod();
		as.protectedMethod();
		System.out.println(as.DefaultVar);
		System.out.println(as.ProtectedVar);
		System.out.println(as.PublicVar);
	}

}
