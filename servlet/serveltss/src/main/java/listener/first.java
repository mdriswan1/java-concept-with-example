package listener;

import java.util.Map;

import org.apache.catalina.connector.Response;

import jakarta.security.auth.message.callback.PrivateKeyCallback.Request;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

/**
 * Application Lifecycle Listener implementation class first
 *
 */
@WebListener
public class first implements HttpSessionListener {

    /**
     * Default constructor. 
     */
    public first() {
        // TODO Auto-generated constructor stub
    }

	/**
     * @see HttpSessionListener#sessionCreated(HttpSessionEvent)
     */
    public void sessionCreated(HttpSessionEvent se)  { 
         // TODO Auto-generated method stub
    }

	/**
     * @see HttpSessionListener#sessionDestroyed(HttpSessionEvent)
     */
    public void sessionDestroyed(HttpSessionEvent se)  { 
         // TODO Auto-generated method stub
    	HttpSession session=se.getSession();
    	String username=(String)session.getAttribute("username");
    	if(username!=null) {
    		Map<String, String> loggedinuser=(Map<String, String>)session.getAttribute("userin");
    		if(loggedinuser!=null) {
    			System.out.println(username);
    			loggedinuser.remove(username);
    			System.out.println("user removed from global registry :"+username);
    			
    		}
    	}
    	System.out.println("session destroyed : "+session.getId());
    }
	
}
