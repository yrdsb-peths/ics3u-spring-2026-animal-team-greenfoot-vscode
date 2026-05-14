import greenfoot.*;

public class Monkey extends Actor
{
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];
<<<<<<< HEAD

    int imageIndex = 0;
    int animationCounter = 0;

=======
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
    public Monkey()
    {
        for(int i = 0; i < idle.length; i++)
        {
<<<<<<< HEAD
            idle[i] = new GreenfootImage("monkey_idle/idle" + i + ".png");
            idle[i].scale(90, 70);
        }

        setImage(idle[0]);
    }

=======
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
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
    public void act()
    {
        if(Greenfoot.isKeyDown("left"))
        {
<<<<<<< HEAD
            setLocation(getX() - 5, getY());
        }
        else if(Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + 5, getY());
=======
            move(-5);

        }
        else if(Greenfoot.isKeyDown("right"))
        {
            move(5);
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
        }

        eat();
        animateMonkey();
    }
<<<<<<< HEAD

    public void animateMonkey()
    {
        animationCounter++;

        if(animationCounter % 8 == 0)
        {
            setImage(idle[imageIndex]);
            imageIndex = (imageIndex + 1) % idle.length;
        }
    }

=======
    
>>>>>>> parent of 3190cbe (adding level and make the droping speed faster)
    public void eat()
    {
        if(isTouching(Banana.class))
        {
            removeTouching(Banana.class);

            MyWorld world = (MyWorld) getWorld();
            world.createBanana();
            world.increaseScore();

            monkeySound.play();
        }
    }
}