public class LinearProgramming {
    int[] key;
    int[] value;
    int size;

    LinearProgramming(int size) {
        this.size = size;
        key = new int[size];
        value = new int[size];
        for (int i = 0; i < size; i++) {
            key[i] = -1;
            value[i] = -1;
        }
    }

    int hashFun(int k) {
        return (2 * k + 3) % size;  // mod by size!
    }

    void insert(int k, int v) {
        int location = hashFun(k);
        int i = location;
        int cnt = 0;
        do {
            if (key[i] == -1) {
                key[i] = k;
                value[i] = v;
                return;  // exit after insertion
            } else if (key[i] == k) {
                value[i] = v;  // update value for existing key
                return;       // exit after update
            } else {
                cnt++;
                i = (location + cnt * cnt) % size;  // quadratic probing
            }
        } while (i != location);
        System.out.println("Hash table is full, cannot insert key: " + k);
    }

    int get(int k) {
        int location = hashFun(k);
        int i = location;
        int cnt = 0;
        do {
            if (key[i] == k) {
                return value[i];
            } else if (key[i] == -1) {
                return -1;  // empty slot means key not found
            } else {
                cnt++;
                i = (location + cnt * cnt) % size;  // quadratic probing
            }
        } while (i != location);
        return -1;  // not found after full loop
    }

    public static void main(String[] args) {
        LinearProgramming lp = new LinearProgramming(10);
        lp.insert(5, 100);
        lp.insert(15, 200);
        lp.insert(25, 300);

        System.out.println(lp.get(5));   // 100
        System.out.println(lp.get(15));  // 200
        System.out.println(lp.get(25));  // 300
        System.out.println(lp.get(35));  // -1 (not found)
    }
}
