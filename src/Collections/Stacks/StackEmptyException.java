package pack.Collections.Stacks;

public class StackEmptyException extends Exception{

	private static final long serialVersionUID = 1L;

	public StackEmptyException(String str, Exception ex) {
		super(str, ex);
	}
	
	public StackEmptyException(String str) {
		super(str);
	}
	
	public StackEmptyException(Exception ex) {
		super(ex);
	}
}
