package lv01;
// [제약 사항]

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 각 수는 0 이상 10000 이하의 정수이다.


// [입력]

// 가장 첫 줄에는 테스트 케이스의 개수 T가 주어지고, 그 아래로 각 테스트 케이스가 주어진다.

// 각 테스트 케이스의 첫 번째 줄에는 10개의 수가 주어진다.


// [출력]

// 출력의 각 줄은 '#t'로 시작하고, 공백을 한 칸 둔 다음 정답을 출력한다.

// (t는 테스트 케이스의 번호를 의미하며 1부터 시작한다.)
public class Solution01 {
    public static void main(String[] args) throws Exception {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int arr[] = new int[10];

        int t = Integer.parseInt(st.nextToken());
        System.out.println(t);

        for (int k = 0; k < t; k++) {
            for (int i = 0; i < 10; i++) {
                
                
                arr[i] = Integer.parseInt(st.nextToken());
                System.out.println();
                System.out.println(arr[i]);
            }
    
        }
    }
}
