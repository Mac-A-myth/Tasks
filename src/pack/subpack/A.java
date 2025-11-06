package pack.subpack;

import pack.Calc;
public class A extends Calc {
public static void main(String[] args) {
	Calc.add(22, 44);
	A a=new A();
	a.sub(17, 5);
}
}