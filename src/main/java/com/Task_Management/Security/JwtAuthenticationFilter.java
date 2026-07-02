package com.Task_Management.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public abstract class JwtAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private JWTUtil jwtUtil;
	
	@Autowired
	private CustomUserDetailsService userDetailsService;
	
	public void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws Exception {
		String header = request.getHeader("Authentication");
		String token = null;
		
		if(StringUtils.hasText(header) && header.startsWith("Bearer ")) {
			token = header.substring(7);
		}
		
		if(token != null && jwtUtil.validateToken(token)) {
			
			String userName = jwtUtil.getUserEmail(token);
			
			UserDetails userDetails = userDetailsService.loaduserByEmail(userName);
			
			UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
			
			authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			SecurityContextHolder.getContext().setAuthentication(authentication);
		}
		
		filterChain.doFilter(request, response);
		
	}
	
}
