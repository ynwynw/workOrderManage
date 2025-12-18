package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GongdanfenleiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongdanfenleiView;


/**
 * 工单分类
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface GongdanfenleiService extends IService<GongdanfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GongdanfenleiView> selectListView(Wrapper<GongdanfenleiEntity> wrapper);
   	
   	GongdanfenleiView selectView(@Param("ew") Wrapper<GongdanfenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GongdanfenleiEntity> wrapper);
   	
   
}

