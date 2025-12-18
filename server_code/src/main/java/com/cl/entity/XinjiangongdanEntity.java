package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 新建工单
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
@TableName("xinjiangongdan")
public class XinjiangongdanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XinjiangongdanEntity() {
		
	}
	
	public XinjiangongdanEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 工单编号
	 */
					
	private String gongdanbianhao;
	
	/**
	 * 标题
	 */
					
	private String biaoti;
	
	/**
	 * 描述
	 */
					
	private String miaoshu;
	
	/**
	 * 工单分类
	 */
					
	private String gongdanfenlei;
	
	/**
	 * 状态
	 */
					
	private String zhuangtai;
	
	/**
	 * 优先级
	 */
					
	private String youxianji;
	
	/**
	 * 创建时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date chuangjianshijian;
	
	/**
	 * 用户
	 */
					
	private String yonghu;
	
	/**
	 * 部门
	 */
					
	private String bumen;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：工单编号
	 */
	public void setGongdanbianhao(String gongdanbianhao) {
		this.gongdanbianhao = gongdanbianhao;
	}
	/**
	 * 获取：工单编号
	 */
	public String getGongdanbianhao() {
		return gongdanbianhao;
	}
	/**
	 * 设置：标题
	 */
	public void setBiaoti(String biaoti) {
		this.biaoti = biaoti;
	}
	/**
	 * 获取：标题
	 */
	public String getBiaoti() {
		return biaoti;
	}
	/**
	 * 设置：描述
	 */
	public void setMiaoshu(String miaoshu) {
		this.miaoshu = miaoshu;
	}
	/**
	 * 获取：描述
	 */
	public String getMiaoshu() {
		return miaoshu;
	}
	/**
	 * 设置：工单分类
	 */
	public void setGongdanfenlei(String gongdanfenlei) {
		this.gongdanfenlei = gongdanfenlei;
	}
	/**
	 * 获取：工单分类
	 */
	public String getGongdanfenlei() {
		return gongdanfenlei;
	}
	/**
	 * 设置：状态
	 */
	public void setZhuangtai(String zhuangtai) {
		this.zhuangtai = zhuangtai;
	}
	/**
	 * 获取：状态
	 */
	public String getZhuangtai() {
		return zhuangtai;
	}
	/**
	 * 设置：优先级
	 */
	public void setYouxianji(String youxianji) {
		this.youxianji = youxianji;
	}
	/**
	 * 获取：优先级
	 */
	public String getYouxianji() {
		return youxianji;
	}
	/**
	 * 设置：创建时间
	 */
	public void setChuangjianshijian(Date chuangjianshijian) {
		this.chuangjianshijian = chuangjianshijian;
	}
	/**
	 * 获取：创建时间
	 */
	public Date getChuangjianshijian() {
		return chuangjianshijian;
	}
	/**
	 * 设置：用户
	 */
	public void setYonghu(String yonghu) {
		this.yonghu = yonghu;
	}
	/**
	 * 获取：用户
	 */
	public String getYonghu() {
		return yonghu;
	}
	/**
	 * 设置：部门
	 */
	public void setBumen(String bumen) {
		this.bumen = bumen;
	}
	/**
	 * 获取：部门
	 */
	public String getBumen() {
		return bumen;
	}

}
