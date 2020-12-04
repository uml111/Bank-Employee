package Collections;

import java.util.*;

public class StackExmpl {

    public static void main(String[] args) {

        Stack<String> games=new Stack<String>();

        games.push("Minecraft");
        games.push("Roblox");
        games.push("Pacman");
        games.push("Mario");

        System.out.println(games);
        System.out.println(games.pop());
        System.out.println(games.peek());

    }
}
