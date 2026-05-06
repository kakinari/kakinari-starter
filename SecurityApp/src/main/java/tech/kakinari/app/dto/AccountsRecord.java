package tech.kakinari.app.dto;

import tech.kakinari.app.entity.Accounts;
import tech.kakinari.app.entity.AccountsEntity;

public record AccountsRecord(
		Long	id,
		String 	username,
		String password,
		String role,
		boolean enabled) implements AccountsEntity {
	@Override
	public Long getId() 		{return id;}
	@Override
	public String getUsername() {return username;}
	@Override
	public String getPassword() {return password;}
	@Override
	public String getRole()		{return role;}
	@Override
	public boolean isEnabled()	{return enabled;}
	public static AccountsRecord fromEntity(AccountsEntity entity) {
		return new AccountsRecord(
				entity.getId(),
				entity.getUsername(),
				entity.getPassword(),
				entity.getRole(),
				entity.isEnabled()
		);
	}
	public AccountsRecord withNewPasswd(String newPassword) {
		return new AccountsRecord(
				this.id,
				this.username,
				newPassword,
				this.role,
				this.enabled
		);
	}
	public Accounts toEntity() {
		return new Accounts(
				this.id,
				this.username,
				this.password,
				this.role,
				this.enabled
		);
	}
	public Accounts toNewEntity() {
		return new Accounts(
				this.username,
				this.password,
				this.role,
				this.enabled
		);
	}
}
