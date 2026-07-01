class Student3{
	String name="";
	int score =-1;
	int attendance=0;
}


public class Exp65_3 {

	public static void main(String[] args) {
		Student3 s1=new Student3();
		Student3 s2=new Student3();
		Student3 s3=new Student3();
		
		s1.name="佐藤";
		s1.score=90;
		s1.attendance=16;
		
		s2.name="田中";
		s2.attendance=8;
		
		s3.name="鈴木";
		s3.score=40;
		s3.attendance=30;
		
		System.out.println("名前："+s1.name);
		System.out.println("点数："+s1.score);
		System.out.println("出席回数："+s1.attendance);
		System.out.println();
		
		System.out.println("名前："+s2.name);
		System.out.println("点数："+s2.score);
		System.out.println("出席回数："+s2.attendance);
		System.out.println();
		
		System.out.println("名前："+s3.name);
		System.out.println("点数："+s3.score);
		System.out.println("出席回数："+s3.attendance);
		System.out.println();
	}

}
