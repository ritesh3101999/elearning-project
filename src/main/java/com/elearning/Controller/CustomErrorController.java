package com.elearning.Controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/error")
public class CustomErrorController implements ErrorController {

	@GetMapping
	public String handleError(HttpServletRequest request, Model model) {
		Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
		Integer statusCode = status != null ? Integer.valueOf(status.toString())
				: HttpStatus.INTERNAL_SERVER_ERROR.value();
		String errorMessage = (String) request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
		Throwable throwable = (Throwable) request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
		if (statusCode == HttpStatus.NOT_FOUND.value() || throwable instanceof NoHandlerFoundException) {
			model.addAttribute("errorTitle", "404 - Not Found");
			errorMessage = "The requested resource was not found.";
		} else if (statusCode == HttpStatus.FORBIDDEN.value() || throwable instanceof AccessDeniedException) {
			model.addAttribute("errorTitle", "403 - Forbidden");
			errorMessage = "You do not have permission to access this resource.";
		} else if (statusCode == HttpStatus.METHOD_NOT_ALLOWED.value()) {
//			model.addAttribute("errorTitle", "405 - Method Not Allowed");
//			errorMessage = "The HTTP method used is not allowed for this endpoint.";
			return "redirect:/error/access-denied";
		} else {
			model.addAttribute("errorTitle", getErrorTitle(statusCode));
			if (errorMessage == null) {
				errorMessage = "An unexpected error occurred.";
			}
		}
		model.addAttribute("statusCode", statusCode);
		model.addAttribute("errorMessage", errorMessage);

		return "error";
	}

	private String getErrorTitle(int statusCode) {
		switch (statusCode) {
		case 400:
			return "400 - Bad Request";
		case 401:
			return "401 - Unauthorized";
		case 403:
			return "403 - Forbidden";
		case 404:
			return "404 - Not Found";
		case 405:
			return "405 - Method Not Allowed";
		case 500:
			return "500 - Internal Server Error";
		default:
			return "Error - " + statusCode;
		}
	}

	@GetMapping("/access-denied")
	public String accessDenied() {
		return "access-denied";
	}
}
