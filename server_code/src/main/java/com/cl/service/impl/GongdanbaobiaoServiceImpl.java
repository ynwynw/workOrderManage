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


import com.cl.dao.GongdanbaobiaoDao;
import com.cl.entity.GongdanbaobiaoEntity;
import com.cl.service.GongdanbaobiaoService;
import com.cl.entity.view.GongdanbaobiaoView;

@Service("gongdanbaobiaoService")
public class GongdanbaobiaoServiceImpl extends ServiceImpl<GongdanbaobiaoDao, GongdanbaobiaoEntity> implements GongdanbaobiaoService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GongdanbaobiaoEntity> page = this.selectPage(
                new Query<GongdanbaobiaoEntity>(params).getPage(),
                new EntityWrapper<GongdanbaobiaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GongdanbaobiaoEntity> wrapper) {
		  Page<GongdanbaobiaoView> page =new Query<GongdanbaobiaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GongdanbaobiaoView> selectListView(Wrapper<GongdanbaobiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GongdanbaobiaoView selectView(Wrapper<GongdanbaobiaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
