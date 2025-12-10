import jm.task.core.beans.Cat;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld helloWorldBean1 =
                (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld helloWorldBean2 =
                (HelloWorld) applicationContext.getBean("helloworld");

        Cat catBean1 =
                (Cat) applicationContext.getBean("cat");
        Cat catBean2 =
                (Cat) applicationContext.getBean("cat");

        System.out.println(helloWorldBean1.getMessage());
        System.out.println(helloWorldBean2.getMessage());
        System.out.println(catBean1.getMessage());
        System.out.println(catBean2.getMessage());

        System.out.println("HelloWorld beans are same: " + (helloWorldBean1 == helloWorldBean2));
        System.out.println("Cat beans are same: " + (catBean1 == catBean2));
    }
}