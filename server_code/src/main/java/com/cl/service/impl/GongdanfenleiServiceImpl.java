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


import com.cl.dao.GongdanfenleiDao;
import com.cl.entity.GongdanfenleiEntity;
import com.cl.service.GongdanfenleiService;
import com.cl.entity.view.GongdanfenleiView;

@Service("gongdanfenleiService")
public class GongdanfenleiServiceImpl extends ServiceImpl<GongdanfenleiDao, GongdanfenleiEntity> implements GongdanfenleiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GongdanfenleiEntity> page = this.selectPage(
                new Query<GongdanfenleiEntity>(params).getPage(),
                new EntityWrapper<GongdanfenleiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GongdanfenleiEntity> wrapper) {
		  Page<GongdanfenleiView> page =new Query<GongdanfenleiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GongdanfenleiView> selectListView(Wrapper<GongdanfenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GongdanfenleiView selectView(Wrapper<GongdanfenleiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
