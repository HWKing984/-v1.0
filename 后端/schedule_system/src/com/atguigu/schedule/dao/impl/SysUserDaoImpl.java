package com.atguigu.schedule.dao.impl;

import com.atguigu.schedule.dao.SysUserDao;
import com.atguigu.schedule.pojo.SysUser;

import java.util.List;

public class SysUserDaoImpl extends BaseDao implements SysUserDao {

    @Override
    public int addSysUser(SysUser sysUser) {
        String sql="insert into sys_user values(DEFAULT,?,?)";
        return baseUpdate(sql,sysUser.getUsername(),sysUser.getUserPwd());
    }

    @Override
    public SysUser findByUsername(String username) {
        String sql="select uid,username,user_pwd userPwd from sys_user where username=?";
        List<SysUser> sysuserList = baseQuery(SysUser.class, sql, username);
        return sysuserList!=null&&sysuserList.size()>0?sysuserList.get(0):null;
    }
}
