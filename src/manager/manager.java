package manager;

import userinf.user;

import javax.lang.model.util.ElementScanner6;
import java.util.ArrayList;
import java.util.Scanner;

public class manager {


    //集合，方便查询和增删改查等一系列操作
    ArrayList<user> list=new ArrayList<user>();


    //注册账号
    public int sign(){
        user u=new user();
        Scanner sc=new Scanner(System.in);
        boolean a=true;
        while (true){
           /* a=true;
            System.out.println("请输入你要注册的用户id：");
            String id=sc.next();
            for (user user : list) {
                if (user.getId().equals(id)){
                    System.out.println("这个id已经存在！请重新输入！");
                    a=false;
                    break;
                }
            }
            if (a){ u.setId(id);
                System.out.println("请输入密码：");
                String passwpord= sc.next();
                u.setPassword(passwpord);
                System.out.println("请输入姓名：");
                String name= sc.next();
                u.setName(name);
                u.setMon(0);
                System.out.println("账号注册成功！");
                list.add(u);
                return 0;
            }else continue;*/
            System.out.println("请输入你要注册的用户id：");
            String id=sc.next();
            int index = run(id);
            if (index==-1){
                u.setId(id);
                System.out.println("请输入密码：");
                String passwpord= sc.next();
                u.setPassword(passwpord);
                System.out.println("请输入姓名：");
                String name= sc.next();
                u.setName(name);
                u.setMon(0);
                System.out.println("账号注册成功！");
                list.add(u);
                System.out.println("账号已经注册成功，需要直接登录吗？按1登录，按2直接退回主菜单");
                int i = sc.nextInt();
                switch (i){
                    case 1:
                        LogIn();
                        return 0;
                    case 2:
                        return 0;
                    default:
                        System.out.println("输入错误，直接退回主菜单");
                        return 0;
                }
            }else {
                System.out.println("这个id已经存在！请重新输入！");
                continue;
            }

        }
    }


    //登录账号
    public int LogIn(){
        Scanner sc=new Scanner(System.in);
        int i=0;
        while (i<6) {
            System.out.println("请输入您的id：");
            String id=sc.next();
            System.out.println("请输入密码：");
            String password=sc.next();
            for (user user : list) {
                if (user.getId().equals(id)&&user.getPassword().equals(password)){
                    System.out.println("登录成功！");
                    return 0;
                }
            }
            i++;
            System.out.println("密码或者账号错误，请重新输入");
        }
        System.out.println("多次输入失败，无法登录");
        return 0;
    }

    //查询账户
    public void check(String id){
        /*int index=0;
        for (user user : list) {
            if (user.getId().equals(id)){
                System.out.println("账户id"+user.getId());
                System.out.println("账户姓名"+user.getName());
                System.out.println("账户余额"+user.getMon());
            }
            index++;
        }
        if (index==list.size()){
            System.out.println("您输入的账户id不存在！！！");
        }*/
        int index = run(id);
        if (index!=-1){
            System.out.println("账户id"+list.get(index).getId());
            System.out.println("账户姓名"+list.get(index).getName());
            System.out.println("账户余额"+list.get(index).getMon());

        }else
            System.out.println("你输入的账户id不存在！！！，查询失败！！！");

    }


    //汇款
    public void add(int add,String id){
        /*for (user user : list) {
            if (user.getId().equals(id)){
                int mon = user.getMon();
                mon+=add;
                user.setMon(mon);
                System.out.println("汇款成功！");
            }
        }*/
        int inedx = run(id);
        if (inedx!=-1){
            list.get(inedx).setMon(list.get(inedx).getMon()+add);


        }else
            System.out.println("该账户id不存在！！");
    }

    //取钱
    public void Withdraw(int wit,String id){
       /* for (user user : list) {
            if (user.getId().equals(id)){
                int mon=user.getMon();
                if(wit>mon){
                    System.out.println("余额不足！");
                }else {
                    mon-=wit;
                    user.setMon(mon);
                    System.out.println("取钱成功!");
                }
            }
        }*/
        int index = run(id);
        if (index!=-1){
            if (list.get(index).getMon()<wit){
                System.out.println("账户余额不足！！！转账失败！！！");
            }else {
                list.get(index).setMon(list.get(index).getMon()-wit);
            }
        }else
            System.out.println("该账户id不存在！！转账失败！！！！！");
    }

    //转账,ida转账账户，idb被转帐账户
    public boolean trans(String ida,String idb,int num){

        int index1=run(ida);
        int index2=run(idb);
        //判断账户是否存在
        if (index1==-1){
            System.out.println("转账账户不存在！");
            return false;
        }else if (index2==-1){
            System.out.println("接受转账账户不存在！");
            return false;
        }
        //转账账户余额是否够
        else if (num>list.get(index1).getMon()){
            System.out.println("转账账户余额不足，转账失败！");
            return  false;
        }

        //没有问题，开始转帐
        list.get(index1).setMon(list.get(index1).getMon()-num);
        list.get(index2).setMon(list.get(index2).getMon()+num);

        return true;


    }

    //遍历列表（减少其它功能的重复代码）
    public  int run(String id){

        int index=0;
        for (user user : list) {
            if (user.getId().equals(id)){
                return index;
            }
            index++;
        }
        return -1;
    }



}
