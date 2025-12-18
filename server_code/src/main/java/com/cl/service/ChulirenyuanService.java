package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChulirenyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChulirenyuanView;


/**
 * 处理人员
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface ChulirenyuanService extends IService<ChulirenyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChulirenyuanView> selectListView(Wrapper<ChulirenyuanEntity> wrapper);
   	
   	ChulirenyuanView selectView(@Param("ew") Wrapper<ChulirenyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChulirenyuanEntity> wrapper);
   	
   
}

