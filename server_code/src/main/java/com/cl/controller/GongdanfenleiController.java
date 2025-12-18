package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.GongdanfenleiEntity;
import com.cl.entity.view.GongdanfenleiView;

import com.cl.service.GongdanfenleiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 工单分类
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
@RestController
@RequestMapping("/gongdanfenlei")
public class GongdanfenleiController {
    @Autowired
    private GongdanfenleiService gongdanfenleiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GongdanfenleiEntity gongdanfenlei,
                                            HttpServletRequest request){
                                    EntityWrapper<GongdanfenleiEntity> ew = new EntityWrapper<GongdanfenleiEntity>();
                                                        
        
        
        PageUtils page = gongdanfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongdanfenlei), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GongdanfenleiEntity gongdanfenlei,
		HttpServletRequest request){
        EntityWrapper<GongdanfenleiEntity> ew = new EntityWrapper<GongdanfenleiEntity>();

		PageUtils page = gongdanfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongdanfenlei), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GongdanfenleiEntity gongdanfenlei){
       	EntityWrapper<GongdanfenleiEntity> ew = new EntityWrapper<GongdanfenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( gongdanfenlei, "gongdanfenlei")); 
        return R.ok().put("data", gongdanfenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GongdanfenleiEntity gongdanfenlei){
        EntityWrapper< GongdanfenleiEntity> ew = new EntityWrapper< GongdanfenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( gongdanfenlei, "gongdanfenlei")); 
		GongdanfenleiView gongdanfenleiView =  gongdanfenleiService.selectView(ew);
		return R.ok("查询工单分类成功").put("data", gongdanfenleiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GongdanfenleiEntity gongdanfenlei = gongdanfenleiService.selectById(id);
		gongdanfenlei = gongdanfenleiService.selectView(new EntityWrapper<GongdanfenleiEntity>().eq("id", id));
        return R.ok().put("data", gongdanfenlei);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GongdanfenleiEntity gongdanfenlei = gongdanfenleiService.selectById(id);
		gongdanfenlei = gongdanfenleiService.selectView(new EntityWrapper<GongdanfenleiEntity>().eq("id", id));
        return R.ok().put("data", gongdanfenlei);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增工单分类")
    public R save(@RequestBody GongdanfenleiEntity gongdanfenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gongdanfenlei);
        gongdanfenleiService.insert(gongdanfenlei);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增工单分类")
    @RequestMapping("/add")
    public R add(@RequestBody GongdanfenleiEntity gongdanfenlei, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gongdanfenlei);
        gongdanfenleiService.insert(gongdanfenlei);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改工单分类")
    public R update(@RequestBody GongdanfenleiEntity gongdanfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gongdanfenlei);
        gongdanfenleiService.updateById(gongdanfenlei);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除工单分类")
    public R delete(@RequestBody Long[] ids){
        gongdanfenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
