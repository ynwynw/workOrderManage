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


import com.cl.dao.GongdanmobanDao;
import com.cl.entity.GongdanmobanEntity;
import com.cl.service.GongdanmobanService;
import com.cl.entity.view.GongdanmobanView;

@Service("gongdanmobanService")
public class GongdanmobanServiceImpl extends ServiceImpl<GongdanmobanDao, GongdanmobanEntity> implements GongdanmobanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GongdanmobanEntity> page = this.selectPage(
                new Query<GongdanmobanEntity>(params).getPage(),
                new EntityWrapper<GongdanmobanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GongdanmobanEntity> wrapper) {
		  Page<GongdanmobanView> page =new Query<GongdanmobanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GongdanmobanView> selectListView(Wrapper<GongdanmobanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GongdanmobanView selectView(Wrapper<GongdanmobanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
