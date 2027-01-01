package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    private int x = 0;

    public B2() {
        super();
    }

    public B2(int num) {
        this.x = num;
    }
    @Override
    public String foo(String str) {
        return str.substring(0, str.length() / (x+ 1));
    }

	public A2 getA(int num) {
        return new B2(num);
    }
}
