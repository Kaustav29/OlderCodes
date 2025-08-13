import java.awt.*;
import java.awt.geom.*;
import java.awt.print.*;
public class Grid implements Printable
   {
    private final double INCH = 72;
    public Grid()
       {
        PrinterJob printJob = PrinterJob.getPrinterJob();   
        printJob.setPrintable(this);
        if(printJob.printDialog())
          {
           try{
               printJob.print();
              }
           catch(Exception PrintException)
              {
               PrintException.printStackTrace();
              }
          }
       }
    public int print(Graphics g , PageFormat pageFormat , int page)
       {
        int i;
        Graphics2D g2d;
        Line2D.Double line = new Line2D.Double();
        if(page == 0)//PRINTING THE GRID
          {
           g2d = (Graphics2D)g;
           g2d.setColor(Color.blue);
           g2d.translate(pageFormat.getImageableX() , pageFormat.getImageableY());
           for(i = 0 ; i<pageFormat.getWidth() ; i+=INCH/2)
              {
                line.setLine(i , 0 , i , pageFormat.getHeight());
                g2d.draw(line);
              }//PRINTING THE VERTICAL LINES
           g2d.setColor(Color.red);
           for(i = 0 ; i<pageFormat.getHeight() ; i+=INCH/2)
              {
                line.setLine(0 , i , pageFormat.getWidth() , i);
                g2d.draw(line);
              }//PRINTING THE HORIZONTAL LINES
           return(PAGE_EXISTS);
          }
        else
           return(NO_SUCH_PAGE);
       }
    }   