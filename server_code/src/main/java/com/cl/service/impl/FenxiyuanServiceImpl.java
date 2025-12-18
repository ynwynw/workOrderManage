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


import com.cl.dao.FenxiyuanDao;
import com.cl.entity.FenxiyuanEntity;
import com.cl.service.FenxiyuanService;
import com.cl.entity.view.FenxiyuanView;

@Service("fenxiyuanService")
public class FenxiyuanServiceImpl extends ServiceImpl<FenxiyuanDao, FenxiyuanEntity> implements FenxiyuanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FenxiyuanEntity> page = this.selectPage(
                new Query<FenxiyuanEntity>(params).getPage(),
                new EntityWrapper<FenxiyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FenxiyuanEntity> wrapper) {
		  Page<FenxiyuanView> page =new Query<FenxiyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<FenxiyuanView> selectListView(Wrapper<FenxiyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FenxiyuanView selectView(Wrapper<FenxiyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
