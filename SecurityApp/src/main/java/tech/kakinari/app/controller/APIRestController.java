/**
 * 
 */
package tech.kakinari.app.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import tech.kakinari.app.dto.AccountsRecord;
import tech.kakinari.app.service.AccountsService;


/**
 * 
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class APIRestController {
	private AccountsService accountsService;

	@PostMapping("/allMrmbers")
	public List<AccountsRecord> allMembers(
			Authentication authentication) {
		if(authentication == null || !authentication.isAuthenticated()) {
			return List.of();
		}
		if(authentication.getAuthorities()
				.stream().noneMatch(
						a -> a.getAuthority()
								.equals("ROLE_ADMIN"))) {
			return List.of();
		}
		return accountsService.findAllEnable();
	}
	
	@PostMapping("/{id}/member")
	public AccountsRecord member(
			Authentication authentication,
			Long id) {
		if(authentication == null || !authentication.isAuthenticated()) {
			return null;
		}
		if(authentication.getAuthorities()
				.stream().noneMatch(
						a -> a.getAuthority()
								.equals("ROLE_ADMIN"))) {
			return null;
		}
		return accountsService.findValid(id).orElse(null);
	}
	
	@PostMapping("/{id}/delete")
	public String deleteMember(
			Authentication authentication,
			Long id) {
		if(authentication == null || !authentication.isAuthenticated()) {
			return "Unauthorized";
		}
		if(authentication.getAuthorities()
				.stream().noneMatch(
						a -> a.getAuthority()
								.equals("ROLE_ADMIN"))) {
			return "Forbidden";
		}
		accountsService.delete(id);
		return "OK";
	}
	
	@PostMapping("/password")
	public String changePassword(
			Authentication authentication,
			String password) {
		if(authentication == null || !authentication.isAuthenticated()) {
			return "Unauthorized";
		}
		var account = accountsService.findValidUser(authentication.getName())
				.orElseThrow();
		accountsService.changePassword(account.getId(), password);
		return "OK";
	}

}
