import java.util.Scanner;

public class LeakyBucket {
    private int bucketSize;
    private int outputRate;
    private int currentSize = 0;

    public LeakyBucket(int bucketSize, int outputRate) {
        this.bucketSize = bucketSize;
        this.outputRate = outputRate;
    }

    // Simulate packet arrival in the bucket
    public void addPacket(int packetSize, int time) {
        System.out.println("\nTime " + time + ": Packet of size " + packetSize + " arrives.");
//check whether packet size is bigger than bucket size
        if (packetSize > bucketSize) {
            System.out.println("❌ Packet size exceeds bucket capacity. Packet discarded.");
            return;
        }
//overflow usecase

        if (currentSize + packetSize > bucketSize) {
            System.out.println("⚠️ Bucket overflow! Some packets discarded.");
        } else {
            currentSize += packetSize;
            System.out.println("✅ Packet added to bucket. Current size: " + currentSize);
        }

        leakPackets();
    }

    // Leak packets at constant rate
    private void leakPackets() {
        if (currentSize == 0) {
            System.out.println("Bucket empty. Nothing to send.");
            return;
        }

        int sent = Math.min(currentSize, outputRate);
        currentSize -= sent;

        System.out.println("📤 Sent " + sent + " packets. Remaining in bucket: " + currentSize);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bucket size (capacity): ");
        int bucketSize = sc.nextInt();

        System.out.print("Enter output rate (packets per time unit): ");
        int outputRate = sc.nextInt();

        LeakyBucket lb = new LeakyBucket(bucketSize, outputRate);

        System.out.print("Enter number of incoming packets: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter size of packet " + i + ": ");
            int packetSize = sc.nextInt();
            lb.addPacket(packetSize, i);
        }

        // Drain remaining packets
        while (lb.currentSize > 0) {
            lb.leakPackets();
        }

        sc.close();
    }
}
