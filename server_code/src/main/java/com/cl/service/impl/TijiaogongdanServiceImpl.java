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


import com.cl.dao.TijiaogongdanDao;
import com.cl.entity.TijiaogongdanEntity;
import com.cl.service.TijiaogongdanService;
import com.cl.entity.view.TijiaogongdanView;

@Service("tijiaogongdanService")
public class TijiaogongdanServiceImpl extends ServiceImpl<TijiaogongdanDao, TijiaogongdanEntity> implements TijiaogongdanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TijiaogongdanEntity> page = this.selectPage(
                new Query<TijiaogongdanEntity>(params).getPage(),
                new EntityWrapper<TijiaogongdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TijiaogongdanEntity> wrapper) {
		  Page<TijiaogongdanView> page =new Query<TijiaogongdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<TijiaogongdanView> selectListView(Wrapper<TijiaogongdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TijiaogongdanView selectView(Wrapper<TijiaogongdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
