/**
 * 
 */
package tech.kakinari.app.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import tech.kakinari.app.repository.AccountsRepository;
import tech.kakinari.app.security.SecurityUser;
/**
 * 
 */
@Service
@RequiredArgsConstructor
public class JpaUserDetailsService implements UserDetailsService {

	private final AccountsRepository accountsRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return accountsRepository.findByUsername(username)
				.map(SecurityUser::new)
				.orElseThrow(() -> new UsernameNotFoundException("ユーザーが見つかりませんでした: " + username));
	}

}
