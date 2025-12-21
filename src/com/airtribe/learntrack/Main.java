package learntrack;

import learntrack.entity.Person;
import learntrack.entity.Student;

/**
 * Hello world!
 *
 */
public class Main
{
    public static void main( String[] args )
    {
        Person s1=new Student(1,"sai","voggu","com","1",true);

        System.out.println( "Hello World!" );
        System.out.println(s1.getDisplayName());

    }
}
