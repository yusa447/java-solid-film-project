package modeller;

import java.util.Scanner;

public abstract class  BaseMenu {
    protected Scanner scanner = new Scanner(System.in);
    protected boolean calisiyor = true;
    protected abstract void menuGoster();
    protected void cikis() {
        calisiyor = false;
    }
}

