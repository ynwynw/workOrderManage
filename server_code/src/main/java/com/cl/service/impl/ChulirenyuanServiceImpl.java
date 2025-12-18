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


import com.cl.dao.ChulirenyuanDao;
import com.cl.entity.ChulirenyuanEntity;
import com.cl.service.ChulirenyuanService;
import com.cl.entity.view.ChulirenyuanView;

@Service("chulirenyuanService")
public class ChulirenyuanServiceImpl extends ServiceImpl<ChulirenyuanDao, ChulirenyuanEntity> implements ChulirenyuanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChulirenyuanEntity> page = this.selectPage(
                new Query<ChulirenyuanEntity>(params).getPage(),
                new EntityWrapper<ChulirenyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChulirenyuanEntity> wrapper) {
		  Page<ChulirenyuanView> page =new Query<ChulirenyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChulirenyuanView> selectListView(Wrapper<ChulirenyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChulirenyuanView selectView(Wrapper<ChulirenyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
