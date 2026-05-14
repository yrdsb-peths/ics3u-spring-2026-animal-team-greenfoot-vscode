import greenfoot.*;

public class Monkey extends Actor
{
    GreenfootSound monkeySound = new GreenfootSound("u_zpj3vbdres-monkey-128368.mp3");
    GreenfootImage[] idle = new GreenfootImage[8];

    int imageIndex = 0;
    int animationCounter = 0;

    public Monkey()
    {
        for(int i = 0; i < idle.length; i++)
        {
            idle[i] = new GreenfootImage("monkey_idle/idle" + i + ".png");
            idle[i].scale(90, 70);
        }

        setImage(idle[0]);
    }

    public void act()
    {
        if(Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - 5, getY());
        }
        else if(Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + 5, getY());
        }

        eat();
        animateMonkey();
    }

    public void animateMonkey()
    {
        animationCounter++;

        if(animationCounter % 8 == 0)
        {
            setImage(idle[imageIndex]);
            imageIndex = (imageIndex + 1) % idle.length;
        }
    }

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