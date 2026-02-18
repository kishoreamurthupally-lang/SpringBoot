package springApp;

// this is loosely coupling  because  we dint create object  we cretae  obj  [ApplicationContext]
// we acess anywhere   that acess cheskotam kosam ea  application context beans.xml   we use
///interface  [ApplicationContext] and class  name ClassPathXmlApplicationContext   dhaniki mana  
///   beans.xml ni  input  ga pampistunam aa constructor  ki 
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployee {

	public static void main(String[] args) {

		System.out.println("main method started ");
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Employee e1=(Employee) context.getBean("emp");
		
		System.out.println(e1.getEid());
		System.out.println(e1.getEname());
		System.out.println(e1.getSalary());

		
		

		
	}

}
