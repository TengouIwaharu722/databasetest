package model;

import java.io.Serializable;

/**
 * ユーザデータ
 * ※Serializableはセッションに保存時に必要
 */
public class User implements Serializable{

	/**	名	*/
	private String name;

	/**	年齢	*/
	private Integer age;

	public User(String name, Integer age) {
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}
	
	
	
	
}
