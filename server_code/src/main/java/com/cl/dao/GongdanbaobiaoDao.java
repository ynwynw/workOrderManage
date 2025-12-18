package com.cl.dao;

import com.cl.entity.GongdanbaobiaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongdanbaobiaoView;


/**
 * 工单报表
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface GongdanbaobiaoDao extends BaseMapper<GongdanbaobiaoEntity> {
	
	List<GongdanbaobiaoView> selectListView(@Param("ew") Wrapper<GongdanbaobiaoEntity> wrapper);

	List<GongdanbaobiaoView> selectListView(Pagination page,@Param("ew") Wrapper<GongdanbaobiaoEntity> wrapper);
	
	GongdanbaobiaoView selectView(@Param("ew") Wrapper<GongdanbaobiaoEntity> wrapper);


}
