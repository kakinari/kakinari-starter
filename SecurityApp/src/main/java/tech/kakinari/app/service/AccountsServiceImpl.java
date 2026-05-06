/**
 * 
 */
package tech.kakinari.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import tech.kakinari.app.dto.AccountsRecord;
import tech.kakinari.app.repository.AccountsRepository;


/**
 * 
 */
@Service
@RequiredArgsConstructor
public class AccountsServiceImpl implements AccountsService {
	private final AccountsRepository accountsRepository;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	@Transactional(readOnly = true)
	public Optional<AccountsRecord> findUser(String username) {
		return accountsRepository.findByUsername(username);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<AccountsRecord> findValidUser(String username) {
		return accountsRepository
					.findByUsernameAndEnabledTrue(username);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsUser(String username) {
		return accountsRepository
					.findByUsername(username)
					.isPresent();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<AccountsRecord> findValid(Long id) {
		return accountsRepository
					.findByIdAndEnabledTrue(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<AccountsRecord> getValidUser(String username, String password) {
		return accountsRepository
					.findByUsername(username)
					.filter(account -> passwordEncoder.matches(password, account.getPassword()));
	}

	@Override
	@Transactional(readOnly = true)
	public List<AccountsRecord> findAllEnable() {
		return accountsRepository
					.findAllByEnabledTrue();
	}

	@Override
	@Transactional(readOnly = true)
	public List<AccountsRecord> findAll() {
		return accountsRepository
					.findAll().stream().map(AccountsRecord::fromEntity).toList();
	}

	@Override
	@Transactional
	public Long save(AccountsRecord accounts) {
		return accountsRepository
					.save(accounts.toEntity())
					.getId();
	}

	@Override
	@Transactional
	public int update(AccountsRecord accounts) {
		return accountsRepository
					.findById(accounts.getId())
					.map(accountsRepository::save)
					.isPresent() ? 1 : 0;
	}

	@Override
	@Transactional
	public void delete(Long id) {
		accountsRepository.deleteById(id);
	}

	@Override
	public void changePassword(Long id, String password) {
		accountsRepository
			.findById(id)
			.map(account -> {
				account.setPassword(passwordEncoder.encode(password));
				return account;
			})
			.ifPresent(accountsRepository::save);
	}
}
