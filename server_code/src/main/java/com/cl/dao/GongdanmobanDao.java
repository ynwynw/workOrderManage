package com.cl.dao;

import com.cl.entity.GongdanmobanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongdanmobanView;


/**
 * 工单模板
 * 
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface GongdanmobanDao extends BaseMapper<GongdanmobanEntity> {
	
	List<GongdanmobanView> selectListView(@Param("ew") Wrapper<GongdanmobanEntity> wrapper);

	List<GongdanmobanView> selectListView(Pagination page,@Param("ew") Wrapper<GongdanmobanEntity> wrapper);
	
	GongdanmobanView selectView(@Param("ew") Wrapper<GongdanmobanEntity> wrapper);


}
