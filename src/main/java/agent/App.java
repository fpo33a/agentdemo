/*

DEMO APP - the agent decodes the encrypted data in properties file ( ok for demo it is just base64 but could be any aes or other enc)

PS C:\frank\agentdemo> java -javaagent:target/agentdemo-1.0.jar -cp . agent/App
[DecodeAgent] Starting agent...
afterLoad
[DecodeAgent] Decoded property: db.password
Decoded password: SecretPassword
PS C:\frank\agentdemo>

app.properties:
db.password=ENC(U2VjcmV0UGFzc3dvcmQ=)

 */


package agent;

import java.io.FileInputStream;
import java.util.Properties;

public class App {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.load(new FileInputStream("app.properties"));
        System.out.println("Decoded password: " + props.getProperty("db.password"));
    }
}
