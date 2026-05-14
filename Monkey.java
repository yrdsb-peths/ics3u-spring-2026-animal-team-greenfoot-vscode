import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Monkey here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Monkey extends Actor
{
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
    
=======
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
    public Monkey()
    {
        for(int i = 0; i < idle.length; i++)
        {
        idle[i] = new GreenfootImage("monkey_idle/idle" + i + ".png");
        setImage(idle[0]);
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        
        for(int i = 0; i < idleLeft.length; i++)
        {
            idleLeft[i] = new GreenfootImage("monkey_idle/idle" + i + ".png");
            idleLeft[i].mirrorHorizontally();
            idleLeft[i].scale(90,70);
        }
        
        animationTimer.mark();
        
        setImage(idleRight[0]);
        
=======
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
=======
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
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
