/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication29;

/**
 *
 * @author malak
 */
public abstract class  User {
protected String name;
	protected String username;
	protected String password;
	protected String phone;
        protected static int  numofusers;
	public User(String name,String username,String password,String phone  ) {
		this.name = name;
		this.username = username;
		this.password = password;
		this.phone = phone;      
                numofusers++;
		
                       

	}

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }
        

    public static int getNumofusers() {
        return numofusers;
    }
	public void ViewPersonalinfo(){
             System.out.println("Name : "+name+"\nusername : "+username+"\npassword : "+password+"\nphone : "+phone);
        } 

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }
        
}
