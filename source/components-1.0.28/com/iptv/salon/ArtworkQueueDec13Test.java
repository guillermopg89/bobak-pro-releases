package com.iptv.salon;
import java.util.*;
import java.util.function.LongSupplier;
import java.lang.management.ManagementFactory;
public final class ArtworkQueueDec13Test {
 static final Runnable NOOP=()->{};static final LongSupplier CLOCK=()->0L;
 static final class Old<K>{
  final LinkedHashMap<K,ArrayDeque<Runnable>> owners=new LinkedHashMap<>();
  void offer(K k,Runnable r){owners.computeIfAbsent(k,x->new ArrayDeque<>()).addLast(r);}
  void cancel(K k){owners.remove(k);}
  boolean isEmpty(){return owners.isEmpty();}
  int drain(int max,long budget,LongSupplier clock){long start=clock.getAsLong();int n=0;while(n<max&&!owners.isEmpty()){if(n>0&&clock.getAsLong()-start>=budget)break;var e=owners.entrySet().iterator().next();K k=e.getKey();var tasks=e.getValue();owners.remove(k);Runnable r=tasks.removeFirst();if(!tasks.isEmpty())owners.put(k,tasks);r.run();n++;}return n;}
 }
 static void check(boolean b){if(!b)throw new AssertionError();}
 static long bench(boolean fast){long start=System.nanoTime();for(int n=0;n<2000;n++){if(fast){var q=new ArtworkFrameQueue<Integer>();for(int i=0;i<30;i++)for(int k=0;k<4;k++)q.offer(k,NOOP);while(!q.isEmpty())q.drain(3,1500000,CLOCK);}else{var q=new Old<Integer>();for(int i=0;i<30;i++)for(int k=0;k<4;k++)q.offer(k,NOOP);while(!q.isEmpty())q.drain(3,1500000,CLOCK);}}return System.nanoTime()-start;}
 public static void main(String[] args){
  var old=new Old<Integer>();var next=new ArtworkFrameQueue<Integer>();List<Integer> a=new ArrayList<>(),b=new ArrayList<>();Random random=new Random(13);int checks=0;
  for(int i=0;i<10000;i++){int k=random.nextInt(7),op=random.nextInt(4),id=i;if(op<2){old.offer(k,()->a.add(id));next.offer(k,()->b.add(id));}else if(op==2){old.cancel(k);next.cancel(k);}else{int jobs=random.nextInt(5);check(old.drain(jobs,1500000,CLOCK)==next.drain(jobs,1500000,CLOCK));}check(old.isEmpty()==next.isEmpty());check(a.equals(b));checks++;}
  var q=new ArtworkFrameQueue<String>();List<String> order=new ArrayList<>();q.offer("a",()->{order.add("a1");q.cancel("a");q.offer("a",()->order.add("a3"));});q.offer("a",()->order.add("a2"));q.offer("b",()->order.add("b"));q.drain(3,1500000,CLOCK);check(order.equals(List.of("a1","b","a3")));checks++;
  for(int i=0;i<3;i++){bench(false);bench(true);}var bean=(com.sun.management.ThreadMXBean)ManagementFactory.getThreadMXBean();bean.setThreadAllocatedMemoryEnabled(true);long thread=Thread.currentThread().getId();long[] t1=new long[7],t2=new long[7],m1=new long[7],m2=new long[7];for(int i=0;i<7;i++){for(int k=0;k<2;k++){boolean fast=(i+k)%2==1;long before=bean.getThreadAllocatedBytes(thread);long time=bench(fast),allocated=bean.getThreadAllocatedBytes(thread)-before;if(fast){t2[i]=time;m2[i]=allocated;}else{t1[i]=time;m1[i]=allocated;}}}Arrays.sort(t1);Arrays.sort(t2);Arrays.sort(m1);Arrays.sort(m2);System.out.printf(Locale.ROOT,"PASS %d equivalence checks; 240000 jobs, median %.2f -> %.2f ms; allocated %.2f -> %.2f MiB (%.1f%% less)%n",checks,t1[3]/1e6,t2[3]/1e6,m1[3]/1048576.0,m2[3]/1048576.0,100.0*(m1[3]-m2[3])/m1[3]);
 }
}
