package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.XinjiangongdanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XinjiangongdanView;


/**
 * 新建工单
 *
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
public interface XinjiangongdanService extends IService<XinjiangongdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XinjiangongdanView> selectListView(Wrapper<XinjiangongdanEntity> wrapper);
   	
   	XinjiangongdanView selectView(@Param("ew") Wrapper<XinjiangongdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XinjiangongdanEntity> wrapper);
   	
   
}

