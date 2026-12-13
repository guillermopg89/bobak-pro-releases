// SPDX-License-Identifier: GPL-3.0-or-later
package com.iptv.salon;

import java.util.List;

/** Persistent per-panel preference, separate from the temporary solo quality. */
final class DualQualityPolicy {
 static final int AUTO=0,MAX=-1,MIN=-2;
 static int valid(int value){return value==MAX||value==MIN||value>=1&&value<=8192?value:AUTO;}
 static int effective(int preference,int panel,int solo,int soloChoice){
  return solo<0?valid(preference):solo==panel?valid(soloChoice):MIN;
 }
 record Format(int height,int fps,int bitrate){}
 /** Manual resolution chooses that resolution (or the closest lower available).
  * MIN prefers the least expensive real variant; MAX the highest resolution.
  * Unknown metadata is not preferred over a known measurement. */
 static int choose(List<Format> formats,int preference){
  if(formats.isEmpty()||preference==AUTO)return -1;
  int best=-1,smallest=-1;
  for(int i=0;i<formats.size();i++){
   Format f=formats.get(i);
   if(smallest<0||compare(f,formats.get(smallest),true)<0)smallest=i;
   if(preference==MIN)continue;
   if(preference>0&&(f.height()<=0||f.height()>preference))continue;
   if(best<0||compare(f,formats.get(best),false)>0)best=i;
  }
  return preference==MIN||best<0?smallest:best;
 }
 private static int compare(Format a,Format b,boolean lowest){
  int h=Integer.compare(known(a.height(),lowest),known(b.height(),lowest));
  if(h!=0)return h;
  int fps=Integer.compare(known(a.fps(),lowest),known(b.fps(),lowest));
  if(fps!=0)return fps;
  return Integer.compare(known(a.bitrate(),lowest),known(b.bitrate(),lowest));
 }
 private static int known(int value,boolean lowest){return value>0?value:lowest?Integer.MAX_VALUE:-1;}
 private DualQualityPolicy(){}
}
