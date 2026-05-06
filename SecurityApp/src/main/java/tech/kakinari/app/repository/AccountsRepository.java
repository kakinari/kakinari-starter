package tech.kakinari.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tech.kakinari.app.dto.AccountsRecord;
import tech.kakinari.app.entity.Accounts;

@Repository
public interface AccountsRepository extends JpaRepository<Accounts, Long> {
	Optional<AccountsRecord> findByUsername(String username);
	Optional<AccountsRecord> findByUsernameAndEnabledTrue(String username);
	Optional<AccountsRecord> findByIdAndEnabledTrue(Long id);
	boolean existsByUsernameAndPassword(String username, String password);
	List<AccountsRecord> findAllByEnabledTrue();
}
