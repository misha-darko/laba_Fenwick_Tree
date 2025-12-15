public class Main {

    public static void main(String[] args) {
        System.out.println("FENWICK TREE DEMO");

        showBitOps();
        testBasic();
        testUpdates();
        testSearch();
        runTests();
    }

    public static void showBitOps() {
        System.out.println("\nBIT OPERATIONS");
        FenwickTree.showBitOps();
    }

    public static void testBasic() {
        System.out.println("\nTEST 1: Basic operations");

        int[] arr = {2, 4, 6, 8, 10, 12, 14};
        FenwickTree ft = new FenwickTree(arr.length);
        ft.buildFast(arr);

        System.out.println("Array: " + FenwickTree.arrToStr(arr));
        System.out.println("Tree: " + FenwickTree.arrToStr(ft.getTreeArray()));

        System.out.println("\nPrefix sums:");
        for (int i = 0; i < arr.length; i++) {
            int fs = ft.sumPref(i);
            int ds = FenwickTree.calcPrefSum(arr, i);
            boolean ok = (fs == ds);
            System.out.printf("sumPref(%d) = %d (direct: %d) %s%n",
                    i, fs, ds, ok ? "OK" : "ERROR");
        }

        System.out.println("\nRange sums:");
        int[][] ranges = {{0, 3}, {1, 4}, {2, 5}, {0, 6}};
        for (int i = 0; i < ranges.length; i++) {
            int l = ranges[i][0];
            int r = ranges[i][1];
            int fs = ft.sumRange(l, r);
            int ds = calcRangeSum(arr, l, r);
            System.out.printf("sumRange(%d, %d) = %d (direct: %d) %s%n",
                    l, r, fs, ds, fs == ds ? "OK" : "ERROR");
        }
    }

    public static void testUpdates() {
        System.out.println("\nTEST 2: Updates");

        int[] arr = {3, 6, 9, 12, 15};
        FenwickTree ft = new FenwickTree(arr.length);
        ft.build(arr);

        System.out.println("Before update:");
        System.out.printf("sumRange(1, 3) = %d%n", ft.sumRange(1, 3));
        System.out.printf("getVal(2) = %d%n", ft.getVal(2));

        ft.upd(2, 7);
        System.out.println("After update(2, 7):");
        System.out.printf("sumRange(1, 3) = %d%n", ft.sumRange(1, 3));
        System.out.printf("getVal(2) = %d%n", ft.getVal(2));

        ft.setVal(2, 25);
        System.out.println("After setVal(2, 25):");
        System.out.printf("getVal(2) = %d%n", ft.getVal(2));
    }

    public static void testSearch() {
        System.out.println("\nTEST 3: Binary search");

        int[] arr = {5, 10, 15, 20, 25, 30};
        FenwickTree ft = new FenwickTree(arr.length);
        ft.build(arr);

        int[] targets = {5, 16, 30, 45, 60, 100};
        for (int i = 0; i < targets.length; i++) {
            int t = targets[i];
            int idx = ft.findBoundZero(t);
            int ps = ft.sumPref(idx);
            System.out.printf("findBoundZero(%2d) = %d (sumPref(%d) = %d)%n",
                    t, idx, idx, ps);
        }
    }

    public static void runTests() {
        System.out.println("\nUNIT TESTS");

        testBuild();
        testUpdate();
        testEdges();

        System.out.println("\nAll tests done!");
    }

    public static void testBuild() {
        int[] a = {4, 8, 12, 16, 20};
        FenwickTree ft = new FenwickTree(a.length);
        ft.build(a);

        boolean pass = true;
        for (int i = 0; i < a.length; i++) {
            int fs = ft.sumPref(i);
            int ds = FenwickTree.calcPrefSum(a, i);
            if (fs != ds) {
                pass = false;
                break;
            }
        }

        System.out.println("Build test: " + (pass ? "PASS" : "FAIL"));
    }

    public static void testUpdate() {
        int[] a = {2, 4, 6, 8, 10};
        FenwickTree ft = new FenwickTree(a.length);
        ft.build(a);

        ft.upd(2, 5);

        boolean pass = true;
        if (ft.getVal(2) != 11) pass = false;
        if (ft.sumRange(0, 2) != 17) pass = false;

        System.out.println("Update test: " + (pass ? "PASS" : "FAIL"));
    }

    public static void testEdges() {
        boolean pass = true;

        int[] one = {7};
        FenwickTree ft1 = new FenwickTree(one.length);
        ft1.build(one);

        if (ft1.sumPref(0) != 7) pass = false;
        if (ft1.sumRange(0, 0) != 7) pass = false;

        try {
            int[] empty = {};
            FenwickTree ft2 = new FenwickTree(empty.length);
            ft2.build(empty);
        } catch (Exception e) {
            pass = false;
        }

        System.out.println("Edge cases test: " + (pass ? "PASS" : "FAIL"));
    }

    private static int calcRangeSum(int[] a, int l, int r) {
        int s = 0;
        for (int i = l; i <= r; i++) {
            s += a[i];
        }
        return s;
    }
}