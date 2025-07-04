#在192.168.100.101 MySQL上建
DROP DATABASE if EXISTS msb_payorder_db;
create database msb_payorder_db character set utf8;
use msb_payorder_db;
create table pay_order (
                           id bigint not null primary key,
                           user_id int default null,
                           product_name varchar(128) default null,
                           `count` int default null
);

grant all on msb_payorder_db.* to 'sharding'@'%' identified by '123456';
flush privileges;

#在192.168.100.102 MySQL上建
DROP DATABASE if EXISTS msb_user_db;
create database msb_user_db character set utf8;
use msb_user_db;
create table users (
                       id int not null primary key,
                       username varchar(255) not null comment '用户名',
                       phone varchar(255) not null comment '注册手机号',
                       password varchar(255) default null comment '用户密码'
) comment "用户表";

grant all on msb_user_db.* to 'sharding'@'%' identified by '123456';
flush privileges;