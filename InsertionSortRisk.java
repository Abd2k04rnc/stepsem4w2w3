class Client {
    String id;
    int riskScore;
    double balance;

    Client(String id, int riskScore, double balance) {
        this.id = id;
        this.riskScore = riskScore;
        this.balance = balance;
    }

    @Override
    public String toString() { return id + ":" + riskScore; }
}

public class InsertionSortRisk {
    public static void main(String[] args) {
        Client[] clients = {
                new Client("clientC", 80, 1000),
                new Client("clientA", 20, 5000),
                new Client("clientB", 50, 2000)
        };

        for (int i = 1; i < clients.length; i++) {
            Client key = clients[i];
            int j = i - 1;
            // Sort by riskScore DESC
            while (j >= 0 && clients[j].riskScore < key.riskScore) {
                clients[j + 1] = clients[j];
                j--;
            }
            clients[j + 1] = key;
        }

        System.out.print("Top 3 risks: ");
        for(Client c : clients) System.out.print(c + " ");
    }
}
