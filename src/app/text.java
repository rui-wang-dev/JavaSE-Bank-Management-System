package app;

import UI.ui;

import java.rmi.server.UID;

public class text {

    //程序注入口
    static void main() {
        ui ui=new ui();
        ui.uiservice();
    }
}
