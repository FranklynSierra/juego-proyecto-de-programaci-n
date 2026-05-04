package input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyBoard implements KeyListener{

    private boolean[] keys=new boolean[256];
    public static boolean UP,LEFT,RIGHT,DOWN,shoot;    

    public KeyBoard(){
        UP=false;
        LEFT=false;
        RIGHT=false;
        DOWN=false;
        shoot=false;
    
    }
    public void update(){
        UP=keys[KeyEvent.VK_UP];
        LEFT=keys[KeyEvent.VK_LEFT];
        RIGHT=keys[KeyEvent.VK_RIGHT];
        DOWN=keys[KeyEvent.VK_DOWN];
        shoot=keys[KeyEvent.VK_SPACE];

    }

    @Override
    public void keyTyped(KeyEvent e) {
      
    }

    @Override
    public void keyPressed(KeyEvent e) {
       keys[e.getKeyCode()]=true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        keys[e.getKeyCode()]=false;
     
    }

}
