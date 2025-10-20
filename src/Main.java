import database.DatabaseConnection;
import gui.LoginFrame;

import javax.swing.*;

// Main class - Entry point for Note Application
public class Main {
    
    // Application starts here
    public static void main(String[] args) {
        // Welcome message
        System.out.println("========================================");
        System.out.println("   Note Application Starting...");
        System.out.println("========================================");
        
        // Test database
        System.out.println("\nTesting database connection...");
        if (DatabaseConnection.testConnection()) {
            System.out.println("✓ Database connection successful!");
        } else {
            System.err.println("✗ Database connection failed!");
            System.err.println("\nNote: Application will start in demo mode without database.");
            System.err.println("Please check:");
            System.err.println("1. XAMPP MySQL service is running");
            System.err.println("2. Database 'notes_db' exists");
            System.err.println("3. Run the setup.sql script in phpMyAdmin");
            
            // Show warning
            JOptionPane.showMessageDialog(null,
                "Database connection failed!\n\n" +
                "Application will start in demo mode.\n\n" +
                "To enable full functionality:\n" +
                "1. Start XAMPP MySQL service\n" +
                "2. Ensure database 'notes_db' exists\n" +
                "3. Run the setup.sql script in phpMyAdmin",
                "Database Warning",
                JOptionPane.WARNING_MESSAGE);
        }
        
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            System.out.println("✓ UI Look and Feel set successfully!");
        } catch (Exception e) {
            System.err.println("✗ Failed to set Look and Feel");
            e.printStackTrace();
        }
        
        // Show login window
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                System.out.println("\nLaunching Login Window...");
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
                System.out.println("✓ Application ready!");
                System.out.println("========================================\n");
            }
        });
    }
}
