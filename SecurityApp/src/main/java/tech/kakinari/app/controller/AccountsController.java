/**
 * 
 */
package tech.kakinari.app.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import lombok.RequiredArgsConstructor;
import tech.kakinari.app.dto.AccountsRecord;
import tech.kakinari.app.form.AccountrRegistryForm;
import tech.kakinari.app.form.PasswordForm;
import tech.kakinari.app.service.AccountsService;
/**
 * 
 */
@Controller
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountsController {
	private final AccountsService accountsService;
	private final PasswordEncoder passwordEncoder;
	
	@GetMapping
	public String showAllAccounts(Model model) {
		model.addAttribute("accounts", accountsService.findAllEnable());
		return "accountsList";
	}

	@GetMapping("/{id}")
	public String showAccount(@PathVariable Long id, Model model) {
		try {
			model.addAttribute("accounts", accountsService.findValid(id).map(List::of)
					.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
		} catch (ResponseStatusException e) {
			model.addAttribute("accounts", Collections.emptyList());
		}
		return "accountsList";
	}
	
	@PostMapping("/{id}/delete")
	public String deleteAccount(@PathVariable Long id, Model model) {
		accountsService.delete(id);
		return "redirect:/accounts";
	}
	
	@GetMapping("/password")
	public ModelAndView showPasswordChangeForm(
			@ModelAttribute PasswordForm form,
			Authentication authentication,
			ModelAndView modelandview) {
		Object principal = authentication.getPrincipal();
		if (principal instanceof AccountsRecord) {
			modelandview.addObject("user", principal);
		}
		// Model population for 'form' is handled by @ModelAttribute; no manual addObject required
		modelandview.setViewName("passwordChangeForm");
		return modelandview;
	}
	
    @PostMapping("/password")
    public ModelAndView changePassword(	@Validated @ModelAttribute PasswordForm form,
						BindingResult bindingResult,
						ModelAndView  modelandview) {
		if (bindingResult.hasErrors()) {
			// ensure form and its BindingResult are present for Thymeleaf to render field errors
			modelandview.addObject("form", form);
			modelandview.addObject(BindingResult.MODEL_KEY_PREFIX + "form", bindingResult);
			modelandview.addObject("error", "入力に誤りがあります");
			modelandview.setViewName("passwordChangeForm");
			return modelandview;
		}
		accountsService.getValidUser(form.getUsername(),form.getCurrentPassword())
			.ifPresentOrElse(user -> {
				accountsService.save(user.withNewPasswd(passwordEncoder.encode(form.getNewPassword())));
				modelandview.addObject("message", "パスワードが変更されました");
				modelandview.setViewName("redirect:/accounts");
			}, () -> {
				modelandview.addObject("error", "現在のパスワードが正しくありません");
				modelandview.setViewName("passwordChangeResult");
			});
			return modelandview;
	}
	
	@GetMapping("/register")
	public ModelAndView showRegistrationForm(
			@ModelAttribute AccountrRegistryForm form,
			ModelAndView modelAndView
			) {
		// Model に "form" としてフォームオブジェクトを追加することで
		// テンプレートの th:object="${form}" に一致させる
		// Model population for 'form' is handled by @ModelAttribute; no manual addObject required
		modelAndView.setViewName("registrationForm");
		return modelAndView;
	}
	
	@PostMapping("/register")
	public ModelAndView register(@Validated @ModelAttribute AccountrRegistryForm form,
									BindingResult bindingResult,
									ModelAndView modelAndView) {
		if (accountsService.existsUser(form.getUsername())) {
			bindingResult.rejectValue("username", "error.username", "ユーザー名は既に存在しています");
			// ensure the form is available to the template under the name 'form'
			modelAndView.addObject("form", form);
			modelAndView.setViewName("registrationForm");
		} else {
			String encodedPassword = passwordEncoder.encode(form.getPassword());
			accountsService.save(form.toDTO(encodedPassword));
			modelAndView.addObject("message", "ユーザーが登録されました");
			modelAndView.setViewName("redirect:/accounts");
		}
		return modelAndView;
	}
}
