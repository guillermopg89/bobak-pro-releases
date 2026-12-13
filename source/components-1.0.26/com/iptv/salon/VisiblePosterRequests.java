// SPDX-License-Identifier: GPL-3.0-or-later
package com.iptv.salon;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/** Main-thread bounded window of attempted HD artwork requests. Completed
 * attempts stay in the window until the card leaves, avoiding repeated misses. */
final class VisiblePosterRequests<T> {
 static final int LIMIT=4;
 private final Map<String,T> requests=new LinkedHashMap<>();
 private final Consumer<T> cancel;
 VisiblePosterRequests(Consumer<T> cancel){this.cancel=cancel;}
 void retain(Set<String> visible){
  for(Iterator<Map.Entry<String,T>> it=requests.entrySet().iterator();it.hasNext();){
   Map.Entry<String,T> entry=it.next();
   if(!visible.contains(entry.getKey())){T old=entry.getValue();it.remove();cancel.accept(old);}
  }
 }
 boolean contains(String id){return requests.containsKey(id);}
 boolean add(String id,T request){
  if(requests.size()>=LIMIT||requests.containsKey(id))return false;
  requests.put(id,request);return true;
 }
 T take(String id){return requests.remove(id);}
 void clear(){for(T request:requests.values())cancel.accept(request);requests.clear();}
}
