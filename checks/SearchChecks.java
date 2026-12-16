package introduction;
import java.util.Arrays;

public class SearchChecks {
    public static boolean rotated() {
        for (int n = 1; n <= 16; n++) {
            for (int offset = 0; offset < n; offset++) {
                int[] a = new int[n];
                for (int i = 0; i < n; i++) a[i] = (i + offset) % n;
                for (int i = 0; i < n; i++)
                    if (BinaryRec.RBS(a, a[i], 0, n - 1) != i) return false;
                if (BinaryRec.RBS(a, -1, 0, n - 1) != -1) return false;
            }
        }
        return true;
    }
    public static boolean emptyMerge() {
        return MergeSort.mergeSort(new int[0]).length == 0;
    }
    public static boolean emptySortRec() { return SortRec.sort(new int[0], 0); }
    public static boolean emptySorted() { return Sortedarr.sorted(new int[0], 0); }
    public static boolean repeatReverse() {
        Recrev.Rev(12);
        Recrev.Rev(34);
        return Recrev.sum == 43;
    }
    public static boolean sorts() {
        java.util.Random random = new java.util.Random(174);
        for (int n = 1; n <= 80; n++) {
            int[] a = random.ints(n, -50, 51).toArray();
            int[] b = a.clone(), c = a.clone(), d = a.clone(), e = MergeSort.mergeSort(a);
            Arrays.sort(a);
            Insertion.Insertion(b);
            Select.selection(c);
            Bubble.Bubble(d);
            for (int[] actual : new int[][]{b,c,d,e})
                if (!Arrays.equals(a, actual)) return false;
        }
        return true;
    }
}
