package main;

import javax.swing.JFrame;

import Estado.EstadoJuego;
import graphics.Assets;
import input.KeyBoard;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

public class Ventana extends JFrame implements Runnable {
  private Canvas canvas;
  private Thread thread;
  private BufferStrategy bs;
  private Graphics g;
  private boolean running = false;
  public static final int ancho = 1000;
  public static final int altura = 600;
  private final int FPS = 60; // Frames per second
  private double TargetTime=100000000/FPS;
  private double delta=0;// Delta time for smooth movemente
  private int AVERAGEFPS= FPS; // Average FPS for performance tracking
  private EstadoJuego estadoJuego;
  private KeyBoard keyBoard;
  
  
  
  public Ventana() {
    
    setTitle("dolor, sangre y cerebro");
    setSize(ancho, altura);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);
    setLocationRelativeTo(null);
   

    canvas = new Canvas();
    keyBoard=new KeyBoard();
    
    canvas.setPreferredSize(new Dimension(ancho, altura));
    canvas.setMaximumSize(new Dimension(ancho, altura));
    canvas.setMinimumSize(new Dimension(ancho, altura));
    canvas.setFocusable(true); // recibir entradas por parte del teclado

    add(canvas);
    canvas.addKeyListener(keyBoard);
     setVisible(true);
  }

  public static void main(String[] args) {
    new Ventana().start();
    
  }

  int x = 0;

  private void update() {
    // Actualizar la lógica del juego aquí
    keyBoard.update();
    estadoJuego.update();

  }

  private void draw() {
    g = bs.getDrawGraphics();

    if (bs == null) {
      return; // Si no hay BufferStrategy, no dibujar
    }
    // Dibujo
    g.setColor(Color.GREEN);
    g.fillRect(0, 0,ancho, altura);
    estadoJuego.draw(g);
     
  


    g.dispose();
    bs.show();
  }

private void init(){
Assets.init();
estadoJuego=new EstadoJuego();
}

  @Override
  public void run() {
   long now=0;
    long lastTime=System.nanoTime();
int frames = 0; // Contador de frames
long time =0; // Tiempo transcurrido
init();
    // bucle de ejecucion
    while (running) {
    
    now = System.nanoTime();
    delta += (now - lastTime) / TargetTime; // Calcular delta time
    time += now - lastTime; // Acumular tiempo transcurrido
    lastTime=now; 
    if (delta >= 1) {
      update(); // Actualizar la lógica del juego
     draw(); // Dibujar en el canvas
      delta--; // Reducir delta para mantener el tiempo
      frames++; // Incrementar el contador de frames
           try {
        Thread.sleep(16); // aproximadamente 60 FPS
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
if (time >= 1000000000) { // Si ha pasado un segundo
        System.out.println("FPS: " + frames); // Imprimir FPS
        AVERAGEFPS = frames; // Actualizar FPS promedio
        frames = 0; // Reiniciar contador de frames
        time = 0; //
 
    }
     
    }
     stop(); // Detener el bucle al finalizar
  }

  private void start() {
    canvas.createBufferStrategy(3); // Preparar antes de iniciar el bucle
    bs = canvas.getBufferStrategy();
    thread = new Thread(this);// this significa que la clase ventana implementa runnable
    thread.start();
    running = true; // iniciar el bucle de ejecucion
    System.out.println("Ventana iniciada");
  }

  private void stop() {
    try {
      thread.join();
      running = false; // detener el bucle de ejecucion
      System.out.println("Ventana detenida");
    } catch (InterruptedException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
  }
}
