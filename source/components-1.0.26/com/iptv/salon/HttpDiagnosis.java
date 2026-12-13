// SPDX-License-Identifier: GPL-3.0-or-later
package com.iptv.salon;

import java.nio.charset.StandardCharsets;
import java.util.*;

/** Returns only fixed diagnostic messages. Never exports response text, URLs, or header values. */
final class HttpDiagnosis {
 static boolean terminal(int code){return code==401||code==403||code==429;}
 static String describe(int code,Map<String,? extends List<String>> headers,byte[] body){
  String type="";
  boolean auth=false;
  if(headers!=null)for(Map.Entry<String,? extends List<String>> e:headers.entrySet()){
   if(e.getKey()==null)continue;
   if(e.getKey().equalsIgnoreCase("Content-Type")&&e.getValue()!=null&&!e.getValue().isEmpty())type=String.valueOf(e.getValue().get(0)).toLowerCase(Locale.ROOT);
   if(e.getKey().equalsIgnoreCase("WWW-Authenticate"))auth=true;
  }
  String text=body==null?"":new String(body,0,Math.min(body.length,4096),StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
  String kind=type.contains("json")?"JSON":type.contains("html")||text.startsWith("<html")||text.startsWith("<!doctype")?"HTML":type.startsWith("text/")?"Texto":body==null||body.length==0?"Sin cuerpo":"Otro";
  String reason="Sin motivo verificable en la respuesta";
  if(code==401||code==403){
   if(auth)reason="El servidor solicita autenticación";
   else if(text.contains("subscription expired")||text.contains("account expired")||text.contains("subscription has expired")||text.contains("suscripción caducada"))reason="La respuesta menciona una suscripción o cuenta caducada";
   else if(text.contains("invalid credentials")||text.contains("invalid username or password")||text.contains("credenciales incorrectas"))reason="La respuesta menciona credenciales incorrectas";
   else if(text.contains("account disabled")||text.contains("account suspended"))reason="La respuesta menciona una cuenta suspendida";
   else if(text.contains("maximum connections")||text.contains("max connections reached")||text.contains("too many connections"))reason="La respuesta menciona un límite de conexiones";
   else if(text.contains("temporarily unavailable")||text.contains("temporary block")||text.contains("temporarily blocked"))reason="La respuesta menciona una indisponibilidad o bloqueo temporal";
   else if(kind.equals("HTML"))reason="Acceso denegado con página HTML; no se puede distinguir entre restricción de red, servidor o cuenta";
   else reason="Acceso denegado; el proveedor debe confirmar la autorización";
  }else if(code==429)reason="Límite de solicitudes; no se reintenta automáticamente";
  else if(code==404)reason="Recurso no encontrado";
  else if(code>=500)reason="Error del servidor";
  else if(code>=300&&code<400)reason="Redirección no completada";
  return "HTTP: "+code+"\nTipo de respuesta: "+kind+"\nMotivo: "+reason+(terminal(code)?"\nReintentos automáticos: bloqueados":"");
 }
}
