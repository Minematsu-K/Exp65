class Student {
	String name;
	int jp;
	int math;
	int eng;
	double average;
}

public class Exp65_challenge1 {

	public static void main(String[] args) {
		Student imanaga = new Student();
		Student ootani = new Student();
		Student okamoto = new Student();
		Student sasaki = new Student();
		Student yamamoto = new Student();

		imanaga.name = "今永";
		imanaga.jp = 78;
		imanaga.math = 84;
		imanaga.eng = 72;
		imanaga.average = (imanaga.jp + imanaga.math + imanaga.eng) / 3;

		ootani.name = "大谷";
		ootani.jp = 66;
		ootani.math = 69;
		ootani.eng = 81;
		ootani.average = (ootani.jp + ootani.math + ootani.eng) / 3;

		okamoto.name = "岡本";
		okamoto.jp = 92;
		okamoto.math = 88;
		okamoto.eng = 90;
		okamoto.average = (okamoto.jp + okamoto.math + okamoto.eng) / 3;

		sasaki.name = "佐々木";
		sasaki.jp = 55;
		sasaki.math = 64;
		sasaki.eng = 70;
		sasaki.average = (sasaki.jp + sasaki.math + sasaki.eng) / 3;

		yamamoto.name = "山本";
		yamamoto.jp = 84;
		yamamoto.math = 75;
		yamamoto.eng = 72;
		yamamoto.average = (yamamoto.jp + yamamoto.math + yamamoto.eng) / 3;

		System.out.println("名前：" + imanaga.name);
		System.out.println("国語：" + imanaga.jp + "点");
		System.out.println("数学：" + imanaga.math + "点");
		System.out.println("英語：" + imanaga.eng + "点");
		System.out.println("平均点：" + imanaga.average + "点");
		System.out.println();

		System.out.println("名前：" + ootani.name);
		System.out.println("国語：" + ootani.jp + "点");
		System.out.println("数学：" + ootani.math + "点");
		System.out.println("英語：" + ootani.eng + "点");
		System.out.println("平均点：" + ootani.average + "点");
		System.out.println();

		System.out.println("名前：" + okamoto.name);
		System.out.println("国語：" + okamoto.jp + "点");
		System.out.println("数学：" + okamoto.math + "点");
		System.out.println("英語：" + okamoto.eng + "点");
		System.out.println("平均点：" + okamoto.average + "点");
		System.out.println();

		System.out.println("名前：" + sasaki.name);
		System.out.println("国語：" + sasaki.jp + "点");
		System.out.println("数学：" + sasaki.math + "点");
		System.out.println("英語：" + sasaki.eng + "点");
		System.out.println("平均点：" + sasaki.average + "点");
		System.out.println();

		System.out.println("名前：" + yamamoto.name);
		System.out.println("国語：" + yamamoto.jp + "点");
		System.out.println("数学：" + yamamoto.math + "点");
		System.out.println("英語：" + yamamoto.eng + "点");
		System.out.println("平均点：" + yamamoto.average + "点");
		System.out.println();
	}

}
