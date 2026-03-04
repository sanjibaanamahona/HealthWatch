import HealthWatch.HomePage;
import HealthWatch.UserAuthSystem;
import HealthWatch.RegisterPage;
import HealthWatch.LoginPage;
import HealthWatch.UserPage;
import HealthWatch.ForgetPasswordPage;
import HealthWatch.ExploreUsPage;
import HealthWatch.AdminLoginPage;
import HealthWatch.CustomerDashboard;
import HealthWatch.DownloadAppPage;
import HealthWatch.ServicesPage;
import HealthWatch.AboutUsPage;
import HealthWatch.ManageServicesPage;
import HealthWatch.RegisteredUsersPage;
import HealthWatch.ManageProductsPage;
import HealthWatch.ProductsPage;


public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            HomePage home = new HomePage();
            home.setVisible(true);  // <-- This line is critical!
        });
    }
}
