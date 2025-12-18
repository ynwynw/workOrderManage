package com.cl.dao;

import com.cl.entity.XinjiangongdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XinjiangongdanView;


/**
 * 新建工单
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface XinjiangongdanDao extends BaseMapper<XinjiangongdanEntity> {
	
	List<XinjiangongdanView> selectListView(@Param("ew") Wrapper<XinjiangongdanEntity> wrapper);

	List<XinjiangongdanView> selectListView(Pagination page,@Param("ew") Wrapper<XinjiangongdanEntity> wrapper);
	
	XinjiangongdanView selectView(@Param("ew") Wrapper<XinjiangongdanEntity> wrapper);


}
