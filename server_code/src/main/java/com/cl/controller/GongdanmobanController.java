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

import com.cl.entity.GongdanmobanEntity;
import com.cl.entity.view.GongdanmobanView;

import com.cl.service.GongdanmobanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 工单模板
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
@RestController
@RequestMapping("/gongdanmoban")
public class GongdanmobanController {
    @Autowired
    private GongdanmobanService gongdanmobanService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GongdanmobanEntity gongdanmoban,
                                                                                            HttpServletRequest request){
                                    EntityWrapper<GongdanmobanEntity> ew = new EntityWrapper<GongdanmobanEntity>();
                                                                                                                                        
        
        
        PageUtils page = gongdanmobanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongdanmoban), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GongdanmobanEntity gongdanmoban,
		HttpServletRequest request){
        EntityWrapper<GongdanmobanEntity> ew = new EntityWrapper<GongdanmobanEntity>();

		PageUtils page = gongdanmobanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongdanmoban), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GongdanmobanEntity gongdanmoban){
       	EntityWrapper<GongdanmobanEntity> ew = new EntityWrapper<GongdanmobanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( gongdanmoban, "gongdanmoban")); 
        return R.ok().put("data", gongdanmobanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GongdanmobanEntity gongdanmoban){
        EntityWrapper< GongdanmobanEntity> ew = new EntityWrapper< GongdanmobanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( gongdanmoban, "gongdanmoban")); 
		GongdanmobanView gongdanmobanView =  gongdanmobanService.selectView(ew);
		return R.ok("查询工单模板成功").put("data", gongdanmobanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GongdanmobanEntity gongdanmoban = gongdanmobanService.selectById(id);
		gongdanmoban = gongdanmobanService.selectView(new EntityWrapper<GongdanmobanEntity>().eq("id", id));
        return R.ok().put("data", gongdanmoban);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GongdanmobanEntity gongdanmoban = gongdanmobanService.selectById(id);
		gongdanmoban = gongdanmobanService.selectView(new EntityWrapper<GongdanmobanEntity>().eq("id", id));
        return R.ok().put("data", gongdanmoban);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增工单模板")
    public R save(@RequestBody GongdanmobanEntity gongdanmoban, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gongdanmoban);
        gongdanmobanService.insert(gongdanmoban);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增工单模板")
    @RequestMapping("/add")
    public R add(@RequestBody GongdanmobanEntity gongdanmoban, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gongdanmoban);
        gongdanmobanService.insert(gongdanmoban);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改工单模板")
    public R update(@RequestBody GongdanmobanEntity gongdanmoban, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gongdanmoban);
        gongdanmobanService.updateById(gongdanmoban);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除工单模板")
    public R delete(@RequestBody Long[] ids){
        gongdanmobanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
