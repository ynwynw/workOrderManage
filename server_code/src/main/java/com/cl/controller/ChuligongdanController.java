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

import com.cl.entity.ChuligongdanEntity;
import com.cl.entity.view.ChuligongdanView;

import com.cl.service.ChuligongdanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 处理工单
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-12 05:51:19
 */
@RestController
@RequestMapping("/chuligongdan")
public class ChuligongdanController {
    @Autowired
    private ChuligongdanService chuligongdanService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChuligongdanEntity chuligongdan,
                                                                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                if(tableName.equals("yonghu")) {
                    chuligongdan.setYonghu((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<ChuligongdanEntity> ew = new EntityWrapper<ChuligongdanEntity>();
                                                                                                                                                                                                                                                                                                            
        
        
        PageUtils page = chuligongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chuligongdan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChuligongdanEntity chuligongdan,
		HttpServletRequest request){
        EntityWrapper<ChuligongdanEntity> ew = new EntityWrapper<ChuligongdanEntity>();

		PageUtils page = chuligongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chuligongdan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChuligongdanEntity chuligongdan){
       	EntityWrapper<ChuligongdanEntity> ew = new EntityWrapper<ChuligongdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chuligongdan, "chuligongdan")); 
        return R.ok().put("data", chuligongdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChuligongdanEntity chuligongdan){
        EntityWrapper< ChuligongdanEntity> ew = new EntityWrapper< ChuligongdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chuligongdan, "chuligongdan")); 
		ChuligongdanView chuligongdanView =  chuligongdanService.selectView(ew);
		return R.ok("查询处理工单成功").put("data", chuligongdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChuligongdanEntity chuligongdan = chuligongdanService.selectById(id);
		chuligongdan = chuligongdanService.selectView(new EntityWrapper<ChuligongdanEntity>().eq("id", id));
        return R.ok().put("data", chuligongdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChuligongdanEntity chuligongdan = chuligongdanService.selectById(id);
		chuligongdan = chuligongdanService.selectView(new EntityWrapper<ChuligongdanEntity>().eq("id", id));
        return R.ok().put("data", chuligongdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增处理工单")
    public R save(@RequestBody ChuligongdanEntity chuligongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chuligongdan);
        chuligongdanService.insert(chuligongdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增处理工单")
    @RequestMapping("/add")
    public R add(@RequestBody ChuligongdanEntity chuligongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chuligongdan);
        chuligongdanService.insert(chuligongdan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改处理工单")
    public R update(@RequestBody ChuligongdanEntity chuligongdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chuligongdan);
        chuligongdanService.updateById(chuligongdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除处理工单")
    public R delete(@RequestBody Long[] ids){
        chuligongdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
