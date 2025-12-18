package com.cl.dao;

import com.cl.entity.ChulirenyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChulirenyuanView;


/**
 * 处理人员
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface ChulirenyuanDao extends BaseMapper<ChulirenyuanEntity> {
	
	List<ChulirenyuanView> selectListView(@Param("ew") Wrapper<ChulirenyuanEntity> wrapper);

	List<ChulirenyuanView> selectListView(Pagination page,@Param("ew") Wrapper<ChulirenyuanEntity> wrapper);
	
	ChulirenyuanView selectView(@Param("ew") Wrapper<ChulirenyuanEntity> wrapper);


}
