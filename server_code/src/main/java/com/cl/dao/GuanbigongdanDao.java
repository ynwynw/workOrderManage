package com.cl.dao;

import com.cl.entity.GuanbigongdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuanbigongdanView;


/**
 * 关闭工单
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface GuanbigongdanDao extends BaseMapper<GuanbigongdanEntity> {
	
	List<GuanbigongdanView> selectListView(@Param("ew") Wrapper<GuanbigongdanEntity> wrapper);

	List<GuanbigongdanView> selectListView(Pagination page,@Param("ew") Wrapper<GuanbigongdanEntity> wrapper);
	
	GuanbigongdanView selectView(@Param("ew") Wrapper<GuanbigongdanEntity> wrapper);


}
