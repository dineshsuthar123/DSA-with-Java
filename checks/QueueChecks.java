package queues;
public class QueueChecks {
    public static boolean capacity() {
        QueueMain.CustomQueue q = new QueueMain.CustomQueue(2);
        return q.insert(3) && q.insert(5) && !q.insert(7);
    }
    public static boolean empty() {
        QueueMain.CustomQueue q = new QueueMain.CustomQueue(2);
        try { q.remove(); return false; }
        catch (Exception expected) { return "Queue is empty".equals(expected.getMessage()); }
    }
}
