package com.cl.dao;

import com.cl.entity.TijiaogongdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TijiaogongdanView;


/**
 * 提交工单
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface TijiaogongdanDao extends BaseMapper<TijiaogongdanEntity> {
	
	List<TijiaogongdanView> selectListView(@Param("ew") Wrapper<TijiaogongdanEntity> wrapper);

	List<TijiaogongdanView> selectListView(Pagination page,@Param("ew") Wrapper<TijiaogongdanEntity> wrapper);
	
	TijiaogongdanView selectView(@Param("ew") Wrapper<TijiaogongdanEntity> wrapper);


}
