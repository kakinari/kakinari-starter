package tech.kakinari.app.entity;

public interface AccountsEntity {
	public Long getId();
	public String getUsername();
	public String getPassword();
	public String getRole();
	public boolean isEnabled();
}
