package come.mbc.addr.main;

import java.util.Scanner;
import come.mbc.addr.dao.AddressDaoSingleton;
import come.mbc.addr.dto.AddressBookDto; 

public class maine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 💡 만능 리모컨(싱글톤)으로 주소록 제어 센터 소환!
        AddressDaoSingleton dao = AddressDaoSingleton.getInstance();
        
        // 🔄 1번 방: 무한 루프 메뉴판 방 개설
        while(true) {
            System.out.println("주소록 프로그램 >>>>>>>>>>>");
            System.out.println("1. 주소록 추가");
            System.out.println("2. 주소록 삭제");
            System.out.println("3. 주소록 검색");
            System.out.println("4. 주소록 수정");    
            System.out.println("5. 모두  출력");
            
            System.out.print("작업 >> ");
            int work = sc.nextInt();
            
            // 🕹️ 2번 방: 사용자가 고른 숫자에 따라 리모컨 버튼을 누르는 기능
            switch(work) {
                case 1:
                    dao.insert();
                    break;
                case 2:
                    dao.delete();
                    break;
                case 3:
                    dao.select();
                    break;
                case 4:
                    dao.update();
                    break;
                case 5:
                    dao.allprint();
                    break;    
            } // 👈 1. switch 방 문을 여기서 닫는다!
            
        } // 👈 2. while 무한 루프 방 문을 여기서 닫는다!
        
    } // 👈 3. main 메서드 문을 여기서 닫는다!
} // 👈 4. maine 클래스 전체 문을 여기서 최종 마감한다!