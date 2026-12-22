package kr.malnote.personal;
import java.nio.file.*;
class Check{public static void main(String[] args)throws Exception{
String[] d=Notes.draft("목요일에 프로그램을 진행하기로 함.\n금요일 오후 반차 예정임.\n교육을 준비함.");
if(!d[1].contains("■ 직원 휴가")||!d[2].contains("프로그램")||!d[0].contains("금요일"))throw new AssertionError();
Files.write(Paths.get("sample.wav"),Notes.wav(32000));Files.write(Paths.get("sample.wav"),new byte[32000],StandardOpenOption.APPEND);System.out.println(d[1]);}}
