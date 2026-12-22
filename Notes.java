package kr.malnote.personal;
import java.util.*;
import java.nio.*;
class Notes {
 static String[] labels={"회의일시","누계 (월 · 연 · 반기)","부서","작성자","참석자","회의안건","특이사항","비고","시설명"};
 static String[][] groups={{"직원 휴가 및 근태","연차|휴가|반차|근태|대체휴무"},{"사업평가 및 사업계획","사업계획|사업평가|예산|지도점검"},{"종사자 업무 및 교육","연수|교육|종사자|직원"},{"프로그램 일정 및 이용인","이용인|행사|프로그램|활동|나들이|파티"},{"기타 논의 및 공지","."}};
 static String[] draft(String text){
 Map<String,List<String>> m=new LinkedHashMap<>();
 List<String> lines=new ArrayList<>(), priority=new ArrayList<>();
 for(String s:text.split("(?<=[.!?。])\\s+|\\n+")){
 s=s.trim(); if(s.isEmpty()) continue;
 lines.add(s);
 if(s.matches(".*(하기로|결정|예정|까지|준비|담당|확정|요청).*"))priority.add(s);
 for(String[] g:groups) if(s.matches(".*("+g[1]+").*")){m.computeIfAbsent(g[0],k->new ArrayList<>()).add(s);break;}
 }
 priority.addAll(lines);
 StringBuilder b=new StringBuilder(),sum=new StringBuilder();
 Set<String> seen=new HashSet<>();
 for(String s:priority)if(seen.add(s)){sum.append("• ").append(s).append("\n");if(seen.size()==4)break;}
 for(String k:m.keySet()){b.append("■ ").append(k).append(" 관련 건\n");for(String s:m.get(k))b.append("- ").append(s).append("\n"); b.append("\n");}
 return new String[]{sum.toString().trim(),b.toString().trim(),String.join(", ",m.keySet())};
 }
 static byte[] wav(int n){
 ByteBuffer b=ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
 b.putInt(0x46464952).putInt(n+36).putInt(0x45564157).putInt(0x20746d66).putInt(16).putShort((short)1).putShort((short)1).putInt(16000).putInt(32000).putShort((short)2).putShort((short)16).putInt(0x61746164).putInt(n);
 return b.array();
 }
}
