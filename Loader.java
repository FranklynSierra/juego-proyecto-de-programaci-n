package Estado;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import graphics.Assets;
import matematica.Vector2D;
import objetosJuego.Movimiento;
import objetosJuego.Zombie;
import objetosJuego.jugador;



public class EstadoJuego {

    private jugador Jugador;
    private ArrayList<Movimiento> movimientos;
   private int zombie;

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }


    public void setMovimientos(ArrayList<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }


    public EstadoJuego(){
         movimientos = new ArrayList<>();
        Jugador=new jugador((new Vector2D(1000/2,600/2)),new Vector2D(),3, Assets.player,this);
        movimientos.add(Jugador);
        zombie=1;
        startWave();
    }
   
private void startWave(){
    double x,y;
    for (int i = 0; i < zombie; i++) {
        x=i%2==0?Math.random()*1000:0;
         y=i%2==0?0:Math.random()*600;
        BufferedImage texture = Assets.zombie;
         movimientos.add(new Zombie(new Vector2D(x,y),new Vector2D(0,1).setDirection(Math.random()*Math.PI*2), 2.0*Math.random()+1, texture, this));
    }
    zombie++;
}
    public void update(){
       
       for(int i=0;i<movimientos.size();i++){
            movimientos.get(i).update();
        }

  /*  for(int i=0;i<movimientos.size();i++){
   if(movimientos.get(i) instanceof Zombie){
    return;
   }
   startWave();
}
*/ 
    

}
    
    public void draw(Graphics g){
        Graphics2D g2d= (Graphics2D)g;
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
       
  for(int i=0;i<movimientos.size();i++){
            movimientos.get(i).draw(g);
        }
    }

}
