package com.beans;

import java.io.InputStream;

public class UploadBean {
private String filename,filekeyword, content, enc, tkey,fid,email,label,branch,dept,op,hashCode,MACenc;

public String getFilekeyword() {
	return filekeyword;
}

public void setFilekeyword(String filekeyword) {
	this.filekeyword = filekeyword;
}

public String getBranch() {
	return branch;
}

public void setBranch(String branch) {
	this.branch = branch;
}

public String getDept() {
	return dept;
}

public String getMACenc() {
	return MACenc;
}

public void setMACenc(String mACenc) {
	MACenc = mACenc;
}

public InputStream getPhoto1() {
	return photo1;
}

public void setDept(String dept) {
	this.dept = dept;
}

public String getOp() {
	return op;
}

public void setOp(String op) {
	this.op = op;
}

public String getLabel() {
	return label;
}

public void setLabel(String label) {
	this.label = label;
}

public String getFilename() {
	return filename;
}

public void setFilename(String filename) {
	this.filename = filename;
}

public String getContent() {
	return content;
}

public void setContent(String content) {
	this.content = content;
}

public String getEnc() {
	return enc;
}

public void setEnc(String enc) {
	this.enc = enc;
}

public String getTkey() {
	return tkey;
}

public void setTkey(String tkey) {
	this.tkey = tkey;
}

public String getFid() {
	return fid;
}

public void setFid(String fid) {
	this.fid = fid;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

private InputStream photo1;
public void setPhoto1(InputStream photo1) {
	// TODO Auto-generated method stub
	this.photo1 = photo1;
}

public InputStream getPhoto() {
	// TODO Auto-generated method stub
	return photo1;
}

public String getHashCode() {
	return hashCode;
}

public void setHashCode(String hashCode) {
	this.hashCode = hashCode;
}




}
