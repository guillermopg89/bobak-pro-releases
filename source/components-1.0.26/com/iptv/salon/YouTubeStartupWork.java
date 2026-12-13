// SPDX-License-Identifier: GPL-3.0-or-later
package com.iptv.salon;

/** Give initial adaptive video transfers a short, bounded head start over passive artwork. */
final class YouTubeStartupWork {
 static final long MAX_DELAY_MS=5000;
 static boolean recommendationsReady(boolean adaptiveVod,boolean playing,int height,long bufferedMs,long sinceFirstFrameMs){
  return !adaptiveVod||!playing||sinceFirstFrameMs>=MAX_DELAY_MS||
    (sinceFirstFrameMs>=1000&&height>=720&&bufferedMs>=3000);
 }
 private YouTubeStartupWork(){}
}
