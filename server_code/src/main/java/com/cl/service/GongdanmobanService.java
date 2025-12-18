package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GongdanmobanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongdanmobanView;


/**
 * 工单模板
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface GongdanmobanService extends IService<GongdanmobanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GongdanmobanView> selectListView(Wrapper<GongdanmobanEntity> wrapper);
   	
   	GongdanmobanView selectView(@Param("ew") Wrapper<GongdanmobanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GongdanmobanEntity> wrapper);
   	
   
}

