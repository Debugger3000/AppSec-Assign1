package com.cm.assign1;

import java.io.Serializable;

public class RegisterForm implements Serializable {

    private static final long serialVersionUID = 1L;

    // credentials
    private String userID;
    private String password;

    // Register form fields
    private String name;
    private String address;
    private String country;
    private String zipcode;
    private String email;
    private String sex;
    private String language;
    private String about;

    // Default constructor (required for JSP useBean)
    public RegisterForm() {
    }

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getZipcode() {
		return zipcode;
	}

	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}
	
	@Override
	public String toString() {
	    return "RegisterForm {" +
	            "\n  userID='" + userID + '\'' +
	            "\n  password='" + password + '\'' +
	            "\n  name='" + name + '\'' +
	            "\n  address='" + address + '\'' +
	            "\n  country='" + country + '\'' +
	            "\n  zipcode='" + zipcode + '\'' +
	            "\n  email='" + email + '\'' +
	            "\n  sex='" + sex + '\'' +
	            "\n  language='" + language + '\'' +
	            "\n  about='" + about + '\'' +
	            "\n}";
	}

}
