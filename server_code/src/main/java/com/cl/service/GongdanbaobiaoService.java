package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GongdanbaobiaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongdanbaobiaoView;


/**
 * 工单报表
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
public interface GongdanbaobiaoService extends IService<GongdanbaobiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GongdanbaobiaoView> selectListView(Wrapper<GongdanbaobiaoEntity> wrapper);
   	
   	GongdanbaobiaoView selectView(@Param("ew") Wrapper<GongdanbaobiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GongdanbaobiaoEntity> wrapper);
   	
   
}

