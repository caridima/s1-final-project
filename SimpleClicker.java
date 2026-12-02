import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SimpleClicker extends JPanel implements MouseListener, MouseMotionListener {
    public int xpress;
	public int ypress;
	public int buttonPressed;
    public SimpleClicker () {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (500, 500);
        myFrame.add (this);
        myFrame.setVisible (true);
                
        addMouseListener (this);
		addMouseMotionListener(this);
    }
    public void paintComponent(Graphics g){

		}
	public void buttonSelection(){
		if( (xpress<=300 && xpress>=200) && (ypress<=300 && ypress>=200)){
			this.buttonPressed=1;
			System.out.println ("1");
		}
		if( (xpress<=300 && xpress>=200) && (ypress<=200 && ypress>=100)){
			this.buttonPressed=2;
			System.out.println ("2");
		}
		if( (xpress<=300 && xpress>=200) && (ypress<=100 && ypress>=0)){
			this.buttonPressed=3;
			System.out.println ("3");
		}
	}
     public void mouseClicked (MouseEvent event) {
	 	System.out.println ("Test");
		this.xpress= event.getX();
		this.ypress= event.getY();
		repaint();
		if( (xpress<=300 && xpress>=200) && (ypress<=300 && ypress>=200)){
			this.buttonPressed=1;
			System.out.println ("1");
		}
		if( (xpress<=300 && xpress>=200) && (ypress<=200 && ypress>=100)){
			this.buttonPressed=2;
			System.out.println ("2");
		}
		if( (xpress<=300 && xpress>=200) && (ypress<=100 && ypress>=0)){
			this.buttonPressed=3;
			System.out.println ("3");
		}

	 }
	public void mouseMoved(MouseEvent event) {
		
	}
	public void mouseDragged (MouseEvent event) {
		
	}
	public void mouseReleased (MouseEvent event) {
		
	}
	
	public void mousePressed (MouseEvent event) {
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}
}


