/**
 * 
 */
package tech.kakinari.app.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import lombok.RequiredArgsConstructor;


/**
 * 
 */
@Controller
@RequiredArgsConstructor
public class Applicationcontroller {

	private JwtService jwtService;

	@GetMapping("/")
	public String index(Authentication authentication,
						Model model) {
		if(authentication != null && authentication.isAuthenticated()) {
            String token = jwtService.generateToken((UserDetails)authentication.getPrincipal()); // JWT生成
            model.addAttribute("jwtToken", token);
        }
		return "index";
	}
}
