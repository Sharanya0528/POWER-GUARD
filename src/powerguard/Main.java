package powerguard;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                // Start POWER GUARD application
                LoginFrame login = new LoginFrame();

                login.setLocationRelativeTo(null);

                login.setVisible(true);

            } catch (Exception e) {

                System.out.println(
                        "Error starting POWER GUARD: "
                                + e.getMessage()
                );

                e.printStackTrace();
            }

        });
    }
}