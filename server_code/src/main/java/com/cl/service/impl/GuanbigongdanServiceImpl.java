package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.GuanbigongdanDao;
import com.cl.entity.GuanbigongdanEntity;
import com.cl.service.GuanbigongdanService;
import com.cl.entity.view.GuanbigongdanView;

@Service("guanbigongdanService")
public class GuanbigongdanServiceImpl extends ServiceImpl<GuanbigongdanDao, GuanbigongdanEntity> implements GuanbigongdanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GuanbigongdanEntity> page = this.selectPage(
                new Query<GuanbigongdanEntity>(params).getPage(),
                new EntityWrapper<GuanbigongdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GuanbigongdanEntity> wrapper) {
		  Page<GuanbigongdanView> page =new Query<GuanbigongdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GuanbigongdanView> selectListView(Wrapper<GuanbigongdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GuanbigongdanView selectView(Wrapper<GuanbigongdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
