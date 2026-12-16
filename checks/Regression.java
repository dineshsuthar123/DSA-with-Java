import queues.*;
import introduction.SearchChecks;
import java.io.*;
import java.util.*;
import HashMaps.HashMapFinal;

public class Regression {
    interface Check { boolean run() throws Exception; }
    static int failed, passed;
    static void test(String name, Check fn) {
        try {
            if (!fn.run()) throw new AssertionError("wrong result");
            passed++;
            System.out.println("PASS " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("FAIL " + name + " / " + t);
        }
    }
    static String output(Runnable action) {
        PrintStream saved = System.out;
        var bytes = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bytes) {
            public void print(String s) {
                if (bytes.size() > 1024) throw new AssertionError("excess output");
                super.print(s);
            }
        });
        try { action.run(); return bytes.toString().trim(); }
        finally { System.setOut(saved); }
    }
    static int height(Object node) throws Exception {
        if (node == null) return -1;
        var left = node.getClass().getDeclaredField("left");
        var right = node.getClass().getDeclaredField("right");
        var cached = node.getClass().getDeclaredField("height");
        left.setAccessible(true); right.setAccessible(true); cached.setAccessible(true);
        int a = height(left.get(node)), b = height(right.get(node));
        int h = Math.max(a,b) + 1;
        if (cached.getInt(node) != h || Math.abs(a-b) > 1)
            throw new AssertionError("stored height " + cached.getInt(node) + ", actual " + h);
        return h;
    }
    public static void main(String[] args) {
        test("circular FIFO", () -> {
            var q = new CircularQueue(2);
            q.insert(10); q.insert(20);
            return q.remove() == 10 && q.remove() == 20;
        });
        test("full circular display", () -> {
            var q = new CircularQueue(2);
            q.insert(10); q.insert(20);
            return output(q::display).replaceAll("\\s","").equals("1020END");
        });
        test("dynamic growth after wraparound", () -> {
            var q = new DynaQueue(2);
            q.insert(1); q.insert(2); q.remove(); q.insert(3); q.insert(4);
            return q.remove()==2 && q.remove()==3 && q.remove()==4;
        });
        test("fixed queue capacity", QueueChecks::capacity);
        test("empty queue removal", QueueChecks::empty);
        test("map retains keys across resize", () -> {
            var map = new HashMapFinal<Integer,Integer>();
            for (int i=0; i<128; i++) {
                map.put(i, i);
                if (!Integer.valueOf(i).equals(map.get(i))) throw new AssertionError("lost key "+i);
            }
            return true;
        });
        test("map removal of absent key", () -> {
            var map = new HashMapFinal<Integer,Integer>();
            map.remove(1);
            var size = map.getClass().getDeclaredField("size");
            size.setAccessible(true);
            return size.getInt(map)==0;
        });
        test("map key with null value", () -> {
            var map = new HashMapFinal<Integer,Integer>();
            map.put(2,null);
            return map.containsKey(2);
        });
        test("AVL cached heights", () -> {
            var root = Trees.AVL.class.getDeclaredField("root");
            root.setAccessible(true);
            for (int[] values : new int[][]{{1,2,3},{3,2,1},{3,1,2},{1,3,2},{5,4,3,2,1,0}}) {
                var avl = new Trees.AVL();
                for (int v: values) { avl.insert(v); height(root.get(avl)); }
            }
            return true;
        });
        test("rotated search including singletons", SearchChecks::rotated);
        test("merge sort empty input", SearchChecks::emptyMerge);
        test("SortRec empty input", SearchChecks::emptySortRec);
        test("Sortedarr empty input", SearchChecks::emptySorted);
        test("repeat reverse", SearchChecks::repeatReverse);
        test("Fibonacci at zero", () -> {
            System.setIn(new ByteArrayInputStream("0\n".getBytes()));
            return output(() -> introduction.Fibonacci.main(new String[0])).equals("0");
        });
        test("bracket check uses its argument", () -> {
            System.setIn(InputStream.nullInputStream());
            return practice.Solution.balanced("{[]}") && !practice.Solution.balanced("([)]");
        });
        test("linked list display terminates", () -> {
            var list = new practice.sol1();
            list.insert(1); list.insert(2);
            return output(list::display).equals("2->1->END");
        });
        test("spiral matrix entry point", () -> Arrays.deepEquals(
            new introduction.Solution().spiralMatrixIII(1,4,0,0),
            new int[][]{{0,0},{0,1},{0,2},{0,3}}));
        test("invalid point update leaves tree unchanged", () -> {
            var tree = new segmentTree(new int[]{10,20});
            try { tree.update(-1,99); } catch (IndexOutOfBoundsException ok) {}
            return tree.query(0,1)==30;
        });
        test("segment tree empty input", () -> {
            try { new segmentTree(new int[0]); return false; }
            catch (IllegalArgumentException ok) { return true; }
        });
        test("lazy tree empty input", () -> {
            try { new SegmentTreeLazy(new int[0]); return false; }
            catch (IllegalArgumentException ok) { return true; }
        });
        test("lazy ranges vs array, 2000 operations", () -> {
            var random = new Random(131);
            int[] a = new int[37];
            var tree = new SegmentTreeLazy(a.clone());
            for(int i=0;i<2000;i++) {
                int l=random.nextInt(a.length), r=random.nextInt(l,a.length);
                if (i%2==0) {
                    int inc=random.nextInt(-50,51);
                    tree.updateRange(l,r,inc);
                    for(int j=l;j<=r;j++) a[j]+=inc;
                } else if (tree.queryRange(l,r)!=Arrays.stream(a,l,r+1).sum()) return false;
            }
            return true;
        });
        test("four sorts vs Arrays.sort", SearchChecks::sorts);
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed != 0) System.exit(1);
    }
}
