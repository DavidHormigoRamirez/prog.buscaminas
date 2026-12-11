public class CoordinateQueue {

    private Coordinate[] queue;

    public CoordinateQueue(int maxSize) {
        this.queue = new Coordinate[maxSize];
    
    }

    public boolean isNotEmpty() {
        return !isEmpty();
    }

    public boolean isEmpty() {
        return queue[0] == null;
    }

    private boolean alreadyQueued(Coordinate coordinate) {

        boolean isQueued = false;
        for (Coordinate c : queue) {
            if (c != null && c.equals(coordinate)) {
                isQueued = true;
            }
        }
        return isQueued;
    }

    public void enqueue(Coordinate coordinate) {

        if (alreadyQueued(coordinate))
            return;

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
        Coordinate coordinate = null;
        if (queue[0] != null) {
            
            coordinate = queue[0];
        
            int index = 1;
            while (index < queue.length) {
                // Movemos a la izquierda
                queue[index-1] = queue[index];
                index++;
            }
            queue[queue.length-1] = null;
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
