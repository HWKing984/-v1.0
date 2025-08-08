package com.atguigu.schedule.pojo;


/*
  1、实体类的类名和表格名称应该对应（对应不是一致）
  2、实体类属性名和表格的列名应该对应
  3、每个属性都必须是私有的
  4、每个属性都应该有getter和setter方法
  5、必须具备无参构造器
  6、应该实现序列化接口（缓存 分布式项目数据传递  可能会将对象序列化）implements Serializable
  7、应该重写类的hashcode和equals方法
  8、toString可写可不写
 */
/*使用lombok帮助我们生成getter、setter、全参构造、无参构造、equals、hashcode
  使用步骤
  1、安装lombok插件
  2、检查是否勾选了enable annotation  processer
  3、导入lombok依赖在实体类添加注释
*/
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor//相当于添加了全参构造
@NoArgsConstructor//相当于添加了无参构造
@Data//get set equals hashcode
public class SysUser implements Serializable {
    private Integer uid;
    private String username;
    private String userPwd;


}
