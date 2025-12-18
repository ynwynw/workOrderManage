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

import com.cl.entity.GuanbigongdanEntity;
import com.cl.entity.view.GuanbigongdanView;

import com.cl.service.GuanbigongdanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 关闭工单
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
@RestController
@RequestMapping("/guanbigongdan")
public class GuanbigongdanController {
    @Autowired
    private GuanbigongdanService guanbigongdanService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GuanbigongdanEntity guanbigongdan,
                                                                                                                                                                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guanbishijianStart,
                    @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guanbishijianEnd,
                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                    if(tableName.equals("yonghu")) {
                    guanbigongdan.setYonghu((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<GuanbigongdanEntity> ew = new EntityWrapper<GuanbigongdanEntity>();
                                                                                                                                                                                                                                                if(guanbishijianStart!=null) ew.ge("guanbishijian", guanbishijianStart);
                    if(guanbishijianEnd!=null) ew.le("guanbishijian", guanbishijianEnd);
                                                                            
        
        
        PageUtils page = guanbigongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guanbigongdan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GuanbigongdanEntity guanbigongdan,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guanbishijianStart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date guanbishijianEnd,
		HttpServletRequest request){
        EntityWrapper<GuanbigongdanEntity> ew = new EntityWrapper<GuanbigongdanEntity>();
                if(guanbishijianStart!=null) ew.ge("guanbishijian", guanbishijianStart);
                if(guanbishijianEnd!=null) ew.le("guanbishijian", guanbishijianEnd);

		PageUtils page = guanbigongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guanbigongdan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GuanbigongdanEntity guanbigongdan){
       	EntityWrapper<GuanbigongdanEntity> ew = new EntityWrapper<GuanbigongdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( guanbigongdan, "guanbigongdan")); 
        return R.ok().put("data", guanbigongdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GuanbigongdanEntity guanbigongdan){
        EntityWrapper< GuanbigongdanEntity> ew = new EntityWrapper< GuanbigongdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( guanbigongdan, "guanbigongdan")); 
		GuanbigongdanView guanbigongdanView =  guanbigongdanService.selectView(ew);
		return R.ok("查询关闭工单成功").put("data", guanbigongdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GuanbigongdanEntity guanbigongdan = guanbigongdanService.selectById(id);
		guanbigongdan = guanbigongdanService.selectView(new EntityWrapper<GuanbigongdanEntity>().eq("id", id));
        return R.ok().put("data", guanbigongdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GuanbigongdanEntity guanbigongdan = guanbigongdanService.selectById(id);
		guanbigongdan = guanbigongdanService.selectView(new EntityWrapper<GuanbigongdanEntity>().eq("id", id));
        return R.ok().put("data", guanbigongdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增关闭工单")
    public R save(@RequestBody GuanbigongdanEntity guanbigongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(guanbigongdan);
        guanbigongdanService.insert(guanbigongdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增关闭工单")
    @RequestMapping("/add")
    public R add(@RequestBody GuanbigongdanEntity guanbigongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(guanbigongdan);
        guanbigongdanService.insert(guanbigongdan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改关闭工单")
    public R update(@RequestBody GuanbigongdanEntity guanbigongdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(guanbigongdan);
        guanbigongdanService.updateById(guanbigongdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除关闭工单")
    public R delete(@RequestBody Long[] ids){
        guanbigongdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
