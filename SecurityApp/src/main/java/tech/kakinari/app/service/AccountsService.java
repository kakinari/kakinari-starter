/**
 * 
 */
package tech.kakinari.app.service;

import java.util.List;
import java.util.Optional;

import tech.kakinari.app.dto.AccountsRecord;


/**
 * 
 */
public interface AccountsService {
	Optional<AccountsRecord> findUser(String username);
	Optional<AccountsRecord> findValidUser(String username);
	Optional<AccountsRecord> findValid(Long id);
	Optional<AccountsRecord> getValidUser(String userName, String password);
	List<AccountsRecord> findAllEnable();
	List<AccountsRecord> findAll();
	Long save(AccountsRecord accounts);
	int update(AccountsRecord accounts);
	void delete(Long id);
	boolean existsUser(String username);
	void changePassword(Long id, String password);
}
