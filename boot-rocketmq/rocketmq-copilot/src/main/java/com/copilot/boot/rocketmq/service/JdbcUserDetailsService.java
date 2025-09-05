package com.copilot.boot.rocketmq.service;

import com.awesomecopilot.common.lang.concurrent.Concurrent;
import com.awesomecopilot.common.lang.concurrent.FutureResult;
import com.awesomecopilot.orm.dao.CriteriaOperations;
import com.awesomecopilot.orm.dao.SQLOperations;
import com.awesomecopilot.security6.authority.WildcardGrantedAuthority;
import com.copilot.boot.rocketmq.dto.SysPermissionDTO;
import com.copilot.boot.rocketmq.dto.SysRoleDTO;
import com.copilot.boot.rocketmq.entity.SysUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Slf4j
@Service
public class JdbcUserDetailsService implements UserDetailsService {

	@Autowired
	private CriteriaOperations criteriaOperations;

	@Autowired
	private SQLOperations sqlOperations;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		SysUser sysUser = criteriaOperations.ensureExists(SysUser.class, "username", username);

		String queryRoleSql = """
				select r.* from sys_user u join sys_user_role ur on u.id = ur.user_id
				JOIN sys_role r on ur.role_id = r.id where u.id=:userId
				""";

		String queryPermissionSql = """
				select p.* from sys_user_role ur join sys_role_permission rp on ur.role_id=rp.role_id join sys_permission p on rp.permission_id = p.id
				where ur.user_id= :userId""";

		FutureResult<List<SysRoleDTO>> roleFuture = Concurrent.submit(() -> {
			return sqlOperations.findList(queryRoleSql,
					"userId",
					sysUser.getId(),
					SysRoleDTO.class);
		});
		FutureResult<List<SysPermissionDTO>> permissionFuture = Concurrent.submit(() -> {
			return sqlOperations.findList(queryPermissionSql,
					"userId",
					sysUser.getId(),
					SysPermissionDTO.class);
		});
		Concurrent.await();

		List<SysRoleDTO> roles = roleFuture.get();
		List<SysPermissionDTO> permissionDTOs = permissionFuture.get();

		/*
		 * SpringSecurity实际上不区分角色和权限, 两者都封装到GrantedAuthority里面, 最后放到User对象中
		 * 只不过默认角色是加了ROLE_前缀的
		 */
		Collection<GrantedAuthority> authorities = new ArrayList<>();
		roles.stream().map((sysRole) -> {
			String role = "ROLE_" + sysRole.getRoleCode().toUpperCase();
			GrantedAuthority grantedAuthority = new WildcardGrantedAuthority(role); //支持权限注解使用通配符
			//GrantedAuthority grantedAuthority = new SimpleGrantedAuthority(role); //这个是SpringSecurity的默认实现, 不支持注解使用通配符
			return grantedAuthority;
		}).forEach(authority -> authorities.add(authority));

		permissionDTOs.stream().map((permission) -> {
			GrantedAuthority authority = new WildcardGrantedAuthority(permission.getCode());
			//GrantedAuthority authority = new SimpleGrantedAuthority(permission.getCode());
			return authority;
		}).forEach(authority -> authorities.add(authority));

		User user = new User(sysUser.getUsername(), sysUser.getPassword(), authorities);
		return user;
	}
}
