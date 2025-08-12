package com.Collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

// Queue is the child interface of collections and Iterable
// Sub interfaces of Queue are - BlockingDeque<E>, BlockingQueue<E>, Deque<E>, TransferQueue<E>
// implementing classes are - AbstractQueue, ArrayBlockingQueue, ArrayDeque, ConcurrentLinkedDeque, ConcurrentLinkedQueue, DelayQueue, LinkedBlockingDeque, LinkedBlockingQueue, LinkedList, LinkedTransferQueue, PriorityBlockingQueue, PriorityQueue, SynchronousQueue
// LinkedList, PriorityQueue, PriorityBlockingQueue

public class QueueInterface {

	public static void main(String[] args) {
		
		Queue obj =  new LinkedList<>();
		
		obj.add(10);      // null inerstion possible
		obj.add(20);     // homogenous and heterogenous elements are possible
		// obj.add(null);  
		//obj.add("venky");
		obj.add(30);
		
		System.out.println(obj.remove()+ " "+obj.peek());
		
		Object ob = obj.remove();	
	Object	peekele = obj.peek();
		
		System.out.println(peekele);
		
		
		Queue<Integer>obj1 =  new LinkedList<Integer>();
		Queue<Byte>   obj2 =  new LinkedList<Byte>();
		Queue<Short>  obj3 =  new LinkedList<Short>();
		Queue<Float>  obj4 =  new LinkedList<Float>();
		Queue<Double> obj5 =  new LinkedList<Double>();
		Queue<Long>   obj6 =  new LinkedList<Long>();
		
		Queue<Integer>obj7 =  new LinkedList<Integer>();
		
		  boolean val  =  obj7.add(6);   // Inserts the specified element into this queue returning true upon success and throwing an "IllegalStateException" if no space is currently available
	      boolean value = obj7.offer(45); // Inserts the specified element into this queue if it is possible to do so immediately without violating capacity restrictions
	     
		  // Object quvale = obj7.remove(); // it removes the head of the queue and return head
		  // the queue is empty: the remove() method throws an exception
		  // NoSuchElementException  will arise if we our queue is empty
		  
		  
		   // Object valueofpoll = obj7.poll(); // Retrieves and removes the head of this queue, or returns null if this queue is empty.
		  
	
	        Integer obb = obj7.element(); // Retrieves, but does not remove, the head of this queue.
	    	
	    	System.out.println(obb);
	    	
	    	Deque<Integer> deque = new ArrayDeque<>();
	    	
	    	deque.add(1);
	    	deque.addFirst(2);
	    	deque.addLast(3);
	    	
	    	System.out.println(deque.poll()+ " "+deque.peek());
	    	
	    	
	    	
	    	
	    	
		
	}

}
