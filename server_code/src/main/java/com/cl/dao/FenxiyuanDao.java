package com.cl.dao;

import com.cl.entity.FenxiyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FenxiyuanView;


/**
 * 分析员
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface FenxiyuanDao extends BaseMapper<FenxiyuanEntity> {
	
	List<FenxiyuanView> selectListView(@Param("ew") Wrapper<FenxiyuanEntity> wrapper);

	List<FenxiyuanView> selectListView(Pagination page,@Param("ew") Wrapper<FenxiyuanEntity> wrapper);
	
	FenxiyuanView selectView(@Param("ew") Wrapper<FenxiyuanEntity> wrapper);


}
