
public class Clock {

    public static void main(String[] args) {
        // int型3つの引数を持つgetSecondsメソッドを呼び出し、処理結果をint型変数に代入
        int result = getSeconds(18, 32, 47);
        System.out.println("1日の経過秒数 : " + result);
    }

    // int型員数つ受け取るgetSecondsメソッドの定義
    public static int getSeconds(int h, int m, int s) {
        int result = h * 3600 + m * 60 + s;
        return result;
    }

}
