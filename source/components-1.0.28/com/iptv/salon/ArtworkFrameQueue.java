package com.iptv.salon;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.function.LongSupplier;
/** Main-thread-only, round-robin delivery with one shared frame budget. */
final class ArtworkFrameQueue<K> {
 private static final class Owner<K>{
  final K key;final ArrayDeque<Runnable> tasks=new ArrayDeque<>();
  Owner(K key){this.key=key;}
 }
 private final HashMap<K,Owner<K>> owners=new HashMap<>();
 private final ArrayDeque<Owner<K>> order=new ArrayDeque<>();
 void offer(K owner,Runnable task){
  java.util.Objects.requireNonNull(task);
  Owner<K> bucket=owners.get(owner);
  if(bucket==null){bucket=new Owner<>(owner);owners.put(owner,bucket);order.addLast(bucket);}
  bucket.tasks.addLast(task);
 }
 void cancel(K owner){Owner<K> bucket=owners.remove(owner);if(bucket!=null)order.remove(bucket);}
 boolean isEmpty(){return order.isEmpty();}
 int drain(int maxJobs,long budgetNs,LongSupplier clock){
  long start=clock.getAsLong();int count=0;
  while(count<maxJobs&&!order.isEmpty()){
   if(count>0&&clock.getAsLong()-start>=budgetNs)break;
   Owner<K> bucket=order.removeFirst();Runnable task=bucket.tasks.removeFirst();
   if(bucket.tasks.isEmpty())owners.remove(bucket.key);else order.addLast(bucket);
   task.run();count++;
  }
  return count;
 }
}
