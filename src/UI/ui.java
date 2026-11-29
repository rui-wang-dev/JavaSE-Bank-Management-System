package UI;

import manager.manager;

import javax.imageio.plugins.tiff.ExifTIFFTagSet;
import javax.naming.ldap.ManageReferralControl;
import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.SortedMap;


//进行ui操作
public class ui {
    public  void uiservice(){
        manager m = new manager();
        System.out.println("===============================================");
        System.out.println("*                                             *");
        System.out.println("*             欢迎进入本银行管理系统!!！           *");
        System.out.println("*                                             *");
        System.out.println("===============================================");


        Scanner sc=new Scanner(System.in);

        while (true){

            System.out.println("1 注册账户");
            System.out.println("2登录账户");
            System.out.println("3查询账户信息");
            System.out.println("4汇款");
            System.out.println("5取款");
            System.out.println("6转账");
            System.out.println("7退出程序");
            System.out.println("下面请选择你的操作");
            int input=sc.nextInt();

            switch (input){
                    case 1:
                        m.sign();
                        break;
                    case 2:
                        m.LogIn();
                        break;
                    case 3:
                        System.out.println("请输入你想要查询的账户id");
                        m.check(sc.next());
                        break;
                    case 4:
                        System.out.println("请输入你的汇款金额和汇款账户的id");
                        m.add(sc.nextInt(), sc.next());
                        break;
                    case 5:
                        System.out.println("请输入你的取款金额和取款账户id");
                        m.Withdraw(sc.nextInt(), sc.next());
                        break;
                    case 6:
                        System.out.println("请依次输入转账账户，接受账户，和转账金额");
                        m.trans(sc.next(),sc.next(),sc.nextInt());
                        break;
                    case 7:
                        System.exit(0);
                    default:
                        System.out.println("输入错误，请重新选择！");
                        break;
            }
        }
    }
}
