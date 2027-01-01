package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {
    private String message;

    public B3(String s) {
        super(s);
        this.message = s;
    }

    @Override
    public String getMessage() {
        return this.message;
    }
    @Override
    public void foo(String s) throws Exception {
        throw new B3(s);
    }
	
}