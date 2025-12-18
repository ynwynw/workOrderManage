package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GuanbigongdanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GuanbigongdanView;


/**
 * 关闭工单
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface GuanbigongdanService extends IService<GuanbigongdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GuanbigongdanView> selectListView(Wrapper<GuanbigongdanEntity> wrapper);
   	
   	GuanbigongdanView selectView(@Param("ew") Wrapper<GuanbigongdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GuanbigongdanEntity> wrapper);
   	
   
}

