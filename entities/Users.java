package entities;

import java.util.Objects;

public class Users {
	private Integer id;
	
	public Users(Integer id) {
		this.id = id;
	}

	public Integer getId() {
		return id;
	}

	public void setCode(Integer id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Users other = (Users) obj;
		return Objects.equals(id, other.id);
	}
	
	
}
