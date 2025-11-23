
public class Triangle {

    public static void main(String[] args) {
        int a = 8;// a辺の長さ
        int b = 8;// b辺の長さ
        int c = 8;// c辺の長さ

        if (a == b && b == c) {
            System.out.println("正三角形です");
        } else if (a == b || b == c) {
            System.out.println("二等辺三角形です");
        } else {
            System.out.println("不等辺三角形です");
        }

    }

}
