/**
 * 
 */
package tech.kakinari.app.form;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import tech.kakinari.app.dto.AccountsRecord;


/**
 * 
 */
@Data
public class AccountrRegistryForm {
	@NotEmpty
	@Size(min = 1, max = 50)
	private String username;
	@NotEmpty
	@Size(min = 8, max = 255)
	private String password;
	@NotEmpty
	@Size(min = 8, max = 255)
	private String confirmPassword;
	@NotEmpty
	@Size(min = 1, max = 50)
	private String role;

	// enabled はフォームで入力しないため内部で扱わない（登録時に常に true を設定する）

	@AssertTrue(message ="パスワードが一致しません")
	public boolean isSamePassword() {
		if (password == null) {
			return confirmPassword == null;
		}
		return password.equals(confirmPassword);
	}
	
	public AccountsRecord toDTO(String encodedPassword) {
		 // 新規登録時は id を null にしてエンティティを persist させる
		 return  new AccountsRecord(null, username, encodedPassword, role, true);
	}

}
