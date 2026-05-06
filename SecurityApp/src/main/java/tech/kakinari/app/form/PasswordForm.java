/**
 * 
 */
package tech.kakinari.app.form;

import java.util.Objects;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * 
 */
@Data
public class PasswordForm {
	@NotEmpty
	@Size(min = 1, max = 50)
	String username;
	@NotEmpty
	@Size(min = 8, max = 255)
	String currentPassword;
	@NotEmpty
	@Size(min = 8, max = 255)
	String newPassword;
	@NotEmpty
	@Size(min = 8, max = 255)
	String confirmPassword;
	
	@AssertTrue(message ="新しいパスワードが一致しません")
	public boolean isSamePassword() { 
		return Objects.equals(newPassword, confirmPassword); 
	}
}
