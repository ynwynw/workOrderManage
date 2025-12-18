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

import com.cl.entity.TijiaogongdanEntity;
import com.cl.entity.view.TijiaogongdanView;

import com.cl.service.TijiaogongdanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 提交工单
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
@RestController
@RequestMapping("/tijiaogongdan")
public class TijiaogongdanController {
    @Autowired
    private TijiaogongdanService tijiaogongdanService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TijiaogongdanEntity tijiaogongdan,
                                                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("yonghu")) {
                    tijiaogongdan.setYonghu((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<TijiaogongdanEntity> ew = new EntityWrapper<TijiaogongdanEntity>();
                                                                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = tijiaogongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tijiaogongdan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,TijiaogongdanEntity tijiaogongdan,
		HttpServletRequest request){
        EntityWrapper<TijiaogongdanEntity> ew = new EntityWrapper<TijiaogongdanEntity>();

		PageUtils page = tijiaogongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tijiaogongdan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TijiaogongdanEntity tijiaogongdan){
       	EntityWrapper<TijiaogongdanEntity> ew = new EntityWrapper<TijiaogongdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( tijiaogongdan, "tijiaogongdan")); 
        return R.ok().put("data", tijiaogongdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TijiaogongdanEntity tijiaogongdan){
        EntityWrapper< TijiaogongdanEntity> ew = new EntityWrapper< TijiaogongdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( tijiaogongdan, "tijiaogongdan")); 
		TijiaogongdanView tijiaogongdanView =  tijiaogongdanService.selectView(ew);
		return R.ok("查询提交工单成功").put("data", tijiaogongdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TijiaogongdanEntity tijiaogongdan = tijiaogongdanService.selectById(id);
		tijiaogongdan = tijiaogongdanService.selectView(new EntityWrapper<TijiaogongdanEntity>().eq("id", id));
        return R.ok().put("data", tijiaogongdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TijiaogongdanEntity tijiaogongdan = tijiaogongdanService.selectById(id);
		tijiaogongdan = tijiaogongdanService.selectView(new EntityWrapper<TijiaogongdanEntity>().eq("id", id));
        return R.ok().put("data", tijiaogongdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增提交工单")
    public R save(@RequestBody TijiaogongdanEntity tijiaogongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(tijiaogongdan);
        tijiaogongdanService.insert(tijiaogongdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增提交工单")
    @RequestMapping("/add")
    public R add(@RequestBody TijiaogongdanEntity tijiaogongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(tijiaogongdan);
        tijiaogongdanService.insert(tijiaogongdan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改提交工单")
    public R update(@RequestBody TijiaogongdanEntity tijiaogongdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tijiaogongdan);
        tijiaogongdanService.updateById(tijiaogongdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除提交工单")
    public R delete(@RequestBody Long[] ids){
        tijiaogongdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
