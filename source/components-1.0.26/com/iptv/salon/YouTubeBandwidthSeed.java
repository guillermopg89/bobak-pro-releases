// SPDX-License-Identifier: GPL-3.0-or-later
package com.iptv.salon;

/** Process-local, conservative seed for a recently measured unmetered network.
 * Never persists network identifiers; stale or changed networks use normal ABR defaults. */
final class YouTubeBandwidthSeed {
 static final long TTL_MS=90000, MAX_SEED=12000000;
 private Object network;
 private long lastAt=-1,previousAt=-1,lastEstimate,previousEstimate;
 private int samples;

 synchronized long get(Object key,long now){
  if(!same(key,now)){clear();return 0;}
  return samples<2||previousAt<0||now-previousAt>TTL_MS?0:Math.min(MAX_SEED,Math.min(lastEstimate,previousEstimate)*3/5);
 }
 synchronized void observe(Object key,long now,long sampleMs,long bytes,long estimate){
  if(key==null){clear();return;}
  if(!same(key,now)){clear();network=key;}
  // Ignore tiny manifests, negligible transfer durations and implausible estimates.
  if(sampleMs<100||bytes<262144||estimate<100000||estimate>200000000)return;
  previousEstimate=lastEstimate;previousAt=lastAt;lastEstimate=estimate;lastAt=now;samples=Math.min(2,samples+1);
 }
 synchronized void observeForNetwork(Object original,Object current,long now,long sampleMs,long bytes,long estimate){
  if(original==null||!original.equals(current)){
   if(network!=null&&network.equals(original))clear();
   return;
  }
  observe(current,now,sampleMs,bytes,estimate);
 }
 private boolean same(Object key,long now){return key!=null&&key.equals(network)&&lastAt>=0&&now>=lastAt&&now-lastAt<=TTL_MS;}
 private void clear(){network=null;lastAt=previousAt=-1;lastEstimate=previousEstimate=0;samples=0;}
}
