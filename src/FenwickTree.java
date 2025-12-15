public class FenwickTree {
    private int[] t;
    private int n;

    public FenwickTree(int sz) {
        this.n = sz;
        this.t = new int[sz + 1];
    }

    public void build(int[] a) {
        if (a.length > n) {
            throw new IllegalArgumentException("Wrong size");
        }

        for (int i = 1; i <= a.length; i++) {
            t[i] = 0;
        }

        for (int i = 0; i < a.length; i++) {
            upd(i, a[i]);
        }
    }

    public void buildFast(int[] a) {
        if (a.length > n) {
            throw new IllegalArgumentException("Wrong size");
        }

        for (int i = 0; i < a.length; i++) {
            t[i + 1] = a[i];
        }

        for (int i = 1; i <= a.length; i++) {
            int p = i + (i & -i);
            if (p <= a.length) {
                t[p] += t[i];
            }
        }
    }

    public void upd(int idx, int val) {
        int i = idx + 1;
        while (i <= n) {
            t[i] += val;
            i += i & -i;
        }
    }

    public int sumPref(int idx) {
        int res = 0;
        int i = idx + 1;
        while (i > 0) {
            res += t[i];
            i -= i & -i;
        }
        return res;
    }

    public int sumRange(int l, int r) {
        if (l < 0 || r >= n || l > r) {
            throw new IllegalArgumentException("Bad range");
        }

        if (l == 0) {
            return sumPref(r);
        }
        return sumPref(r) - sumPref(l - 1);
    }

    public int findBound(int target) {
        int k = 0;
        int mask = findHighBit(n);

        for (; mask > 0; mask >>= 1) {
            int next = k + mask;
            if (next <= n && t[next] < target) {
                k = next;
                target -= t[k];
            }
        }
        return k;
    }

    public int findBoundZero(int target) {
        int res = findBound(target);
        return res > 0 ? res - 1 : 0;
    }

    public int getVal(int idx) {
        return sumRange(idx, idx);
    }

    public void setVal(int idx, int val) {
        int cur = getVal(idx);
        upd(idx, val - cur);
    }

    public int getSize() {
        return n;
    }

    public int[] getTreeArray() {
        int[] copy = new int[t.length];
        for (int i = 0; i < t.length; i++) {
            copy[i] = t[i];
        }
        return copy;
    }

    private int findHighBit(int x) {
        if (x == 0) return 0;
        int bit = 1;
        while (bit <= x) {
            bit <<= 1;
        }
        return bit >> 1;
    }

    public static String arrToStr(int[] a) {
        if (a.length == 0) return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < a.length; i++) {
            sb.append(a[i]);
            if (i < a.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static int calcPrefSum(int[] a, int idx) {
        int s = 0;
        for (int i = 0; i <= idx; i++) {
            s += a[i];
        }
        return s;
    }

    public static void showBitOps() {
        System.out.println("x & -x gives lowest bit:");

        int[] nums = {24, 18, 9, 32, 6};
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            int low = x & -x;
            System.out.printf("x = %2d, -x = %3d, x & -x = %2d%n", x, -x, low);
        }
    }
}