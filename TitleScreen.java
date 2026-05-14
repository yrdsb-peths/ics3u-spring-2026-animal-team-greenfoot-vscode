import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class TitleScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class TitleScreen extends World
{
    Label titleLabel = new Label("Hungry Monkey", 60);
    public TitleScreen()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        addObject(titleLabel, getWidth()/2, 125);
        prepare();
    }

    public void act()
    {
        if(Greenfoot.isKeyDown("space"))
        {
            MyWorld gameWorld = new MyWorld();
            Greenfoot.setWorld(gameWorld);
        }
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Monkey monkey = new Monkey();
        addObject(monkey,463,81);
        monkey.setLocation(476,71);
        monkey.setLocation(310,139);
        monkey.setLocation(307,100);
        monkey.setLocation(305,74);
        monkey.setLocation(290,55);
        monkey.setLocation(296,53);
        monkey.setLocation(303,53);
        monkey.setLocation(301,57);
        Label label = new Label("Use ◄ and ► to Move", 35);
        addObject(label,getWidth()/2,219);
        label.setLocation(302,249);
        label.setLocation(280,263);
        Label label2 = new Label("Press <space> to Start ", 35);
        addObject(label2,getWidth()/2,318);
        label.setLocation(322,226);
        label2.setLocation(348,292);
        label.setLocation(320,224);
        label2.setLocation(293,293);
        label.setLocation(322,227);
        label.setLocation(312,215);
        label.setLocation(300,208);
        label2.setLocation(301,285);
        label2.setLocation(298,257);
        label2.setLocation(294,257);
        label2.setLocation(301,256);
        label2.setLocation(333,261);
        label2.setLocation(335,260);
        label2.setLocation(266,265);
        label.setLocation(264,163);
        label.setLocation(327,178);
        label.setLocation(311,186);
        label2.setLocation(328,218);
        label2.setLocation(306,222);
        label2.setLocation(304,223);
        label2.setLocation(313,226);
        label2.setLocation(326,282);
        label.setLocation(315,202);
        label2.setLocation(334,269);
        label2.setLocation(300,254);
        label2.setLocation(314,251);
    }
}
