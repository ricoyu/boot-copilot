# 一 Maven依赖

引入了依赖

```xml
<dependency>
    <groupId>com.awesomecopilot</groupId>
    <artifactId>copilot-spring-security6-starter</artifactId>
</dependency>
```

剩下的只需要实现一个JdbcUserDetailsService即可, 从数据库里面根据username查询出用户信息, 包含密码, 角色, 权限, 最后封装到org.springframework.security.core.userdetails.User对象里返回即可



# 二 数据库Schema

```mysql
DROP DATABASE IF EXISTS copilot_auth;
CREATE DATABASE copilot_auth default character SET utf8 default collate utf8_general_ci;

DROP USER IF EXISTS copilot@'%';
CREATE USER copilot@'%' identified by '123456';
GRANT ALL on copilot_auth.* to copilot@'%';

use copilot_auth;
```

1. sys_user

   ```mysql
   drop table if exists sys_user;
   create table sys_user(
       id int primary key auto_increment,
       username VARCHAR(50) not null,
       password VARCHAR(100) not null,
       nickname VARCHAR(50) not null,
       email VARCHAR(50) not null,
       status TINYINT default 0,
       creater VARCHAR(50),
       create_time datetime,
       updater VARCHAR(50),
       update_time datetime);
   
   INSERT INTO `sys_user` (`id`, `username`, `password`, `nickname`, `email`, `status`, `creater`, `create_time`, `updater`, `update_time`) VALUES (1, 'yuxh', '$2a$10$YIm4d0W9oHzIG6DLWsFTNOJscI3peSz6gRzcTeW/58TQAbwkJuniC', '三少爷', 'ricoyu520@gmail.com', 0, 'system', '2022-10-12 17:01:45', 'system', '2022-10-12 17:01:51');
   ```

2. sys_user_role

   ```mysql
   drop table if exists sys_user_role;
   CREATE TABLE sys_user_role (
      id INT PRIMARY KEY auto_increment,
      user_id INT,
      role_id INT);
   INSERT INTO `sys_user_role` (`id`, `user_id`, `role_id`) VALUES (1, 1, 1);
   ```

3. sys_role

   ```mysql
   drop table if exists sys_role;
   CREATE TABLE sys_role (
     id INT PRIMARY KEY auto_increment,
     role_code VARCHAR ( 20 ) NOT NULL,
     role_description VARCHAR ( 50 ),
     creater VARCHAR ( 50 ),
     create_time datetime,
     updater VARCHAR ( 50 ),
     update_time datetime);
   
   INSERT INTO `sys_role` (`id`, `role_code`, `role_description`, `creater`, `create_time`, `updater`, `update_time`) VALUES (1, 'admin', '系统管理员', 'system', '2022-10-12 17:04:41', 'system', '2022-10-12 17:04:46');
   ```

4. sys_role_Permission

   ```mysql
   drop table if exists sys_role_permission;
   CREATE TABLE sys_role_permission (
    id INT PRIMARY KEY auto_increment,
    role_id INT NOT NULL,
    permission_id INT NOT NULL);
   
   INSERT INTO `sys_role_permission` (`id`, `role_id`, `permission_id`) 
   VALUES 
   (1, 1, 1), (2, 1, 2), (3, 1, 3), (4, 1, 6);
   ```

   

5. sys_permission

   ```mysql
   drop table if exists sys_permission;
   CREATE TABLE sys_permission (
       id INT PRIMARY KEY auto_increment,
       `CODE` VARCHAR( 20 ),
       create_user VARCHAR (50),
       create_time datetime,
       update_user VARCHAR(50),
       update_time datetime
   );
   
   INSERT INTO `sys_permission` (`id`, `CODE`, `create_user`, `create_time`, `update_user`, `update_time`) VALUES 
   (1, 'member:read', 'system', '2022-10-12 17:06:33', 'system', '2022-10-12 17:06:40'),
   (2, 'member:write', 'system', '2022-10-12 17:06:33', 'system', '2022-10-12 17:06:40'),
   (3, 'member:read', 'system', '2022-10-12 17:06:33', 'system', '2022-10-12 17:06:40'),
   (4, 'user:read',  'system', '2022-10-12 17:06:33', 'system', '2022-10-12 17:06:40'),
   (5, 'user:write', 'system', '2022-10-12 17:06:33', 'system', '2022-10-12 17:06:40'),
   (6, 'user:*', 'system', '2022-10-12 17:06:33', 'system', '2022-10-12 17:06:40');
   ```



# 三 关键配置

要把下面的开关打开, 否则默认不会配置DaoAuthenticationProvider, 导致无法认证UsernamePasswordAuthenticationToken

```yaml
copilot:
  security6:
    user-pass-login:
      enabled: true
```



