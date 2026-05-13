public class GuildMain {

    public static void main(String[] args) {

        // Upcasting: semua disimpan sebagai Agent (polymorphism)
        Agent[] agents = {
                new Hacker("ZeroCool", 100),
                new Cyborg("TitanX", 120)
        };

        System.out.println("=== BATTLE DIMULAI ===\n");

        for (int turn = 1; turn <= 3; turn++) {

            System.out.println("TURN " + turn);

            try {
                // Hacker menyerang Cyborg
                agents[1].takeDamage(25);
                agents[0].ultimateSkill();

                // Cyborg menyerang Hacker
                agents[0].takeDamage(30);
                agents[1].ultimateSkill();

            } catch (DeadAgentException e) {
                // menangkap custom exception agar program tidak crash
                System.out.println("💀 EXCEPTION: " + e.getMessage());
                break;
            }

            System.out.println("----------------------\n");
        }

        System.out.println("=== CEK HACKABLE ===");

        for (Agent a : agents) {

            // instanceof untuk cek kemampuan Hackable
            if (a instanceof Hackable) {

                // downcasting dari Agent ke Hackable
                Hackable h = (Hackable) a;
                h.bypassFirewall();
            }
        }

        System.out.println("\n=== GAME SELESAI ===");
    }
}