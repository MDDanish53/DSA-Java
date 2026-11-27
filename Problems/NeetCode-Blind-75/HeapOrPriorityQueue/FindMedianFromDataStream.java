import java.util.PriorityQueue;

class FindMedianFromDataStream {

  PriorityQueue<Integer> minheap;
  PriorityQueue<Integer> maxheap;

  public FindMedianFromDataStream() {
    minheap = new PriorityQueue<>();
    maxheap = new PriorityQueue<>((a, b) -> (b - a));
  }

  public void addNum(int num) {
    maxheap.offer(num);

    // check the order, it must be <=
    if (!minheap.isEmpty() && !maxheap.isEmpty() && maxheap.peek() > minheap.peek()) {
      int val = maxheap.poll();
      minheap.offer(val);
    }

    // check size, if difference is 2, make it 1
    if (minheap.size() > maxheap.size() + 1) {
      int val = minheap.poll();
      maxheap.offer(val);
    }

    if (maxheap.size() > minheap.size() + 1) {
      int val = maxheap.poll();
      minheap.offer(val);
    }
  }

  public double findMedian() {
    if (maxheap.size() > minheap.size()) {
      return maxheap.peek();
    } else if (minheap.size() > maxheap.size()) {
      return minheap.peek();
    } else {
      return (maxheap.peek() + minheap.peek()) / 2.0;
    }
  }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */