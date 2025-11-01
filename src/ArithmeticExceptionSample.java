
public class ArithmeticExceptionSample {

    public static void main(String[] args) {

        int i = 3;

        // StringクラスのvalueOfメソッドを使って変換する
        String str1 = String.valueOf(i);

        // 空文字を足し算して変換する
        String str2 = "" + i;

        // String型からint型への変換
        int ii = Integer.parseInt(str1);

        // String型からlong型への変換
        long ll = Long.parseLong(str2);

    }

}
