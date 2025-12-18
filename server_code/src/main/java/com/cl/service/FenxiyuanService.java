package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FenxiyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FenxiyuanView;


/**
 * 分析员
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface FenxiyuanService extends IService<FenxiyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FenxiyuanView> selectListView(Wrapper<FenxiyuanEntity> wrapper);
   	
   	FenxiyuanView selectView(@Param("ew") Wrapper<FenxiyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FenxiyuanEntity> wrapper);
   	
   
}

