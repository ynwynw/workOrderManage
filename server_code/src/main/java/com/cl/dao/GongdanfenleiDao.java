package com.cl.dao;

import com.cl.entity.GongdanfenleiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongdanfenleiView;


/**
 * 工单分类
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface GongdanfenleiDao extends BaseMapper<GongdanfenleiEntity> {
	
	List<GongdanfenleiView> selectListView(@Param("ew") Wrapper<GongdanfenleiEntity> wrapper);

	List<GongdanfenleiView> selectListView(Pagination page,@Param("ew") Wrapper<GongdanfenleiEntity> wrapper);
	
	GongdanfenleiView selectView(@Param("ew") Wrapper<GongdanfenleiEntity> wrapper);


}
