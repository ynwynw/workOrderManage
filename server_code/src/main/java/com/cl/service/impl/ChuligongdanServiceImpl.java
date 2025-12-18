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


import com.cl.dao.ChuligongdanDao;
import com.cl.entity.ChuligongdanEntity;
import com.cl.service.ChuligongdanService;
import com.cl.entity.view.ChuligongdanView;

@Service("chuligongdanService")
public class ChuligongdanServiceImpl extends ServiceImpl<ChuligongdanDao, ChuligongdanEntity> implements ChuligongdanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChuligongdanEntity> page = this.selectPage(
                new Query<ChuligongdanEntity>(params).getPage(),
                new EntityWrapper<ChuligongdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChuligongdanEntity> wrapper) {
		  Page<ChuligongdanView> page =new Query<ChuligongdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChuligongdanView> selectListView(Wrapper<ChuligongdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChuligongdanView selectView(Wrapper<ChuligongdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
