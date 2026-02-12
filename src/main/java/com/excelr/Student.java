package com.excelr;

public class Student {
     private int Studentid=123;
     private String Studentname="Balu";
     private int Studentmarks=100;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int studentid, String studentname, int studentmarks) {
		super();
		Studentid = studentid;
		Studentname = studentname;
		Studentmarks = studentmarks;
	}
	public int getStudentid() {
		return Studentid;
	}
	public void setStudentid(int studentid) {
		Studentid = studentid;
	}
	public String getStudentname() {
		return Studentname;
	}
	public void setStudentname(String studentname) {
		Studentname = studentname;
	}
	public int getStudentmarks() {
		return Studentmarks;
	}
	public void setStudentmarks(int studentmarks) {
		Studentmarks = studentmarks;
	}
	@Override
	public String toString() {
		return "Student [Studentid=" + Studentid + ", Studentname=" + Studentname + ", Studentmarks=" + Studentmarks
				+ "]";
	}
     
}
