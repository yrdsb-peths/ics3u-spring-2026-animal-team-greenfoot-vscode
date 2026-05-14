import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Monkey here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Monkey extends Actor
{
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
    
    public Monkey()
    {
        for(int i = 0; i < idle.length; i++)
        {
        idle[i] = new GreenfootImage("monkey_idle/idle" + i + ".png");
        setImage(idle[0]);
        }
    }
    
    int imageIndex = 0;
    public void animateMonkey()
    {
        setImage(idle[imageIndex]);
        imageIndex = (imageIndex) + 1 % idle.length;
    }
    
    public void act()
    {
        // Add your action code here.
        if(Greenfoot.isKeyDown("left"))
        {
            move(-5);

        }
        else if(Greenfoot.isKeyDown("right"))
        {
            move(5);
        }
        
        eat();
        
        animateMonkey();
    }
    
    public void eat()
    {
        if(isTouching(Banana.class)){
            removeTouching(Banana.class);
            MyWorld world = (MyWorld) getWorld();
            world.createBanana();
            world.increaseScore();
            monkeySound.play();
        }
    }
}
