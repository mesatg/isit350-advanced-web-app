
package beans;

import java.io.Serializable;
//import java.security.Security;
import java.util.Hashtable;

import javax.naming.Context;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public class ActiveDirectoryBean extends Object implements Serializable {

    private static final long serialVersionUID = 1L;

    private DirContext adContext;
    private Hashtable<String, String> adEnv;

    public boolean connectToAD(String username, String password) {
        boolean success = false;
        try {
            //Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());

        	adEnv = new Hashtable<String, String>(11);
        	adEnv.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
        	adEnv.put(Context.PROVIDER_URL,
        	    "ldap://ec2-52-23-156-160.compute-1.amazonaws.com:389"); // HOCANINKİNİ AYNEN KULLAN
        	adEnv.put(Context.SECURITY_AUTHENTICATION, "simple");
        	adEnv.put(Context.SECURITY_PRINCIPAL,
        	    "CN=" + username + ",CN=Users,DC=isit350,DC=fa25,DC=course");
        	adEnv.put(Context.SECURITY_CREDENTIALS, password);

        	adContext = new InitialDirContext(adEnv);
        	success = true;


        } catch (Exception e) {
            e.printStackTrace();
            success = false;
        }
        return success;
    }

    public DirContext getAdContext() {
        return adContext;
    }
}
