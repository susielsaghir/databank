import javax.security.auth.login.AppConfigurationEntry;

public interface AppService {

    //every service MUST implement this method
    void execute (AppConfigurationEntry config);
}
