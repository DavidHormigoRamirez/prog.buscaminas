public class CoordinateQueue {

    private Coordinate[] queue;
    private int head;
    private int tail;

    public CoordinateQueue(int maxSize) {
        this.queue = new Coordinate[maxSize];
        this.head = 0;
        this.tail = 0;
    }

    public void enqueue(Coordinate coordinate) {

        int index = 0;
        while (index < queue.length && queue[index] != null) {
            index++;
        }
        if (index < queue.length)
            queue[index] = coordinate;
        else
            throw new RuntimeException("Queue is full");

    }

    public Coordinate dequeue() {
        Coordinate coordinate ;
        if (queue[0] == null)
            throw new RuntimeException("Queue is empty");
        coordinate = queue[0];
        int index = 1;
        while (index < queue.length) {
            // Movemos a la izquierda
            queue[index-1] = queue[index];
            index++;
        }
        return coordinate;



    }

    @Override
    public String toString() {
        StringBuilder representation = new StringBuilder("[ ");
        for (Coordinate c: this.queue) {
            if (c != null) {
                representation.append(c).append(" ,");
            }
        }
        representation.append(" ]\n");
        return representation.toString();
    }

    public Coordinate peek() {
        return queue[0];
    }
}
