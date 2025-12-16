package com.ecommerce.pvp.auth;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import com.ecommerce.pvp.auth.dtos.AdminRequest;
import com.ecommerce.pvp.auth.model.Role;
import com.ecommerce.pvp.dtos.LoginRequest;
import com.ecommerce.pvp.dtos.LoginResponse;
import com.ecommerce.pvp.dtos.RoleResponseDTO;
import com.ecommerce.pvp.entity.User;
import com.ecommerce.pvp.repository.UserRepository;
import com.ecommerce.pvp.responseandexception.JwtResponse;
import com.ecommerce.pvp.responseandexception.LogInResponseDTO;
import com.ecommerce.pvp.responseandexception.PVPException;
import com.ecommerce.pvp.responseandexception.PvpError;
import com.ecommerce.pvp.responseandexception.PvpExceptionHandler;
import com.ecommerce.pvp.responseandexception.PvpResponse;
import com.ecommerce.pvp.responseandexception.PvpSuccess;
import com.ecommerce.pvp.util.JwtRequest;
import com.ecommerce.pvp.util.JwtTokenUtil;



@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger LOGGER = LogManager.getLogger(AuthController.class);


@Autowired
private AuthService authService;

@Autowired
private JwtTokenUtil jwtTokenUtil;

@Autowired 
private AuthenticationManager authenticationManager;

@Autowired
private UserRepository userRepository;
/**create super admin
 * one admin will exist
*/
@PostMapping("/super-admin")
public ResponseEntity<PvpResponse> createSuperAdmin(@RequestBody AdminRequest request) {

    User superAdmin = authService.createSuperAdmin(request);

    String requestId = MDC.get("requestId");

    PvpResponse body = PvpResponse.success(
            PvpSuccess.SUPER_ADMIN_CREATED,
            superAdmin,
            requestId
    );


    return ResponseEntity.status(HttpStatus.CREATED).body(body);
}

//Login and generate token
@RequestMapping(value = "/authenticate", method = RequestMethod.POST)
	public ResponseEntity<?> createAuthenticationToken(@RequestBody JwtRequest authenticationRequest) throws Exception {
		User userCred = userRepository.findByEmail(authenticationRequest.getEmail())
				.orElseThrow(() -> new PVPException(PvpError.EMAIL_NOT_FOUND, HttpStatus.NOT_FOUND));
		LOGGER.info("first line of create authentication");
		Authentication authentication = authenticate(userCred.getUsername(), authenticationRequest.getPassword());
		LOGGER.info("Second line of create authentication");
		// final UserDetails userDetails = userDetailsService
		// .loadUserByUsername(authenticationRequest.getUsername());
		// final String token = jwtTokenUtil.generateToken(userDetails);
		LOGGER.info("4th  line of create authentication");
		SecurityContextHolder.getContext().setAuthentication(authentication);
		final String token = jwtTokenUtil.generateToken(authentication);
		return ResponseEntity.ok(new JwtResponse(token, getLogInResponse()));
	}


    private Authentication authenticate(String username, String password) throws Exception {
		try {
			LOGGER.info("1st  line of authenticate method");
			Authentication authentication = authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(username, password));
			LOGGER.info("2nd  line of authenticate method");
			return authentication;
		} catch (InternalAuthenticationServiceException e) {
			// throw new Exception("USER_DISABLED", e);
			if (e.getCause() instanceof DisabledException)
				throw new PVPException(PvpError.ACCOUNT_NOT_ACTIVE, HttpStatus.BAD_REQUEST);
			else {
				e.printStackTrace();
				throw new PVPException(PvpError.INTERNAL_SERVER, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (BadCredentialsException e) {
			// throw new Exception("INVALID_CREDENTIALS", e);
			throw new PVPException(PvpError.INVALID_CREDENTIALS, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			e.printStackTrace();
			throw new PVPException(PvpError.INTERNAL_SERVER, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}



    	private LogInResponseDTO getLogInResponse() {
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		User userCred = userRepository.findByUsername(userName)
				.orElseThrow(() -> new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));
		List<String> roles = Role.getRoles(userCred.getRoles());
		List<RoleResponseDTO> roleResponse = roles.stream().map(role -> {
			RoleResponseDTO roleResponseDTO = new RoleResponseDTO();

			if (role.equals("SuperAdmin")) {
				roleResponseDTO.setRole("SuperAdmin");
				//roleResponseDTO.setStatus(mentorRepository.findByUserCred(userCred).get().getRegistrationStatus());
			} else if (role.equals("Admin")) {
				roleResponseDTO.setRole("Admin");
				//roleResponseDTO.setStatus(lawyerRepository.findByUserCred(userCred).get().getRegistrationStatus());
			} else if (role.equals("StoreStaff")) {
				roleResponseDTO.setRole("StoreStaff");
				//roleResponseDTO.setStatus(userProfileRepository.findByUserCred(userCred).get().getRegistrationStatus());
			} else if (role.equals("Customer")) {
				roleResponseDTO.setRole("Customer");
				//roleResponseDTO.setStatus(alumniRepository.findByUserCred(userCred).get().getRegistrationStatus());
			} else {
				roleResponseDTO.setRole("OTHER");
				//roleResponseDTO.setStatus(0);
			}
			return roleResponseDTO;
		}).collect(Collectors.toList());
		return new LogInResponseDTO(userCred.getId(), userCred.getName(),
				roleResponse);

	}


    //create adminby super admin
    @PostMapping("/admins")
    public ResponseEntity<?> createAdmin(
            @RequestBody AdminRequest request
    ) {
        User admin = authService.createAdmin(request);
        return ResponseEntity.ok(admin);
    }


    //create store staff by admin

    @PostMapping("/store-staff")
    public ResponseEntity<?> createStoreStaff(
            @RequestBody AdminRequest request
    ) {
        User staff = authService.createStoreStaff(request);
        return ResponseEntity.ok(staff);
    }
}
