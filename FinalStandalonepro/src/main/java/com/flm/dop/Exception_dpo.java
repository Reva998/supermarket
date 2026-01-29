package com.flm.dop;

import java.util.Date;

public class Exception_dpo {
private String mess;
private Date arr;
@Override
public String toString() {
	return "Exception_dpo [mess=" + mess + ", arr=" + arr + ", status=" + status + "]";
}
public Exception_dpo() {
	super();
}
public Exception_dpo(String mess, Date arr, String status) {
	super();
	this.mess = mess;
	this.arr = arr;
	this.status = status;
}
public String getMess() {
	return mess;
}
public void setMess(String mess) {
	this.mess = mess;
}
public Date getArr() {
	return arr;
}
public void setArr(Date arr) {
	this.arr = arr;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
private String status;
}
