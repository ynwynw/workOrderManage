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

import com.cl.entity.XinjiangongdanEntity;
import com.cl.entity.view.XinjiangongdanView;

import com.cl.service.XinjiangongdanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 新建工单
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-12 05:51:18
 */
@RestController
@RequestMapping("/xinjiangongdan")
public class XinjiangongdanController {
    @Autowired
    private XinjiangongdanService xinjiangongdanService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XinjiangongdanEntity xinjiangongdan,
                                                                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                if(tableName.equals("yonghu")) {
                    xinjiangongdan.setYonghu((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<XinjiangongdanEntity> ew = new EntityWrapper<XinjiangongdanEntity>();
                                                                                                                                                                                                                                                                                                            
        
        
        PageUtils page = xinjiangongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xinjiangongdan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XinjiangongdanEntity xinjiangongdan,
		HttpServletRequest request){
        EntityWrapper<XinjiangongdanEntity> ew = new EntityWrapper<XinjiangongdanEntity>();

		PageUtils page = xinjiangongdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xinjiangongdan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XinjiangongdanEntity xinjiangongdan){
       	EntityWrapper<XinjiangongdanEntity> ew = new EntityWrapper<XinjiangongdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xinjiangongdan, "xinjiangongdan")); 
        return R.ok().put("data", xinjiangongdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XinjiangongdanEntity xinjiangongdan){
        EntityWrapper< XinjiangongdanEntity> ew = new EntityWrapper< XinjiangongdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xinjiangongdan, "xinjiangongdan")); 
		XinjiangongdanView xinjiangongdanView =  xinjiangongdanService.selectView(ew);
		return R.ok("查询新建工单成功").put("data", xinjiangongdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XinjiangongdanEntity xinjiangongdan = xinjiangongdanService.selectById(id);
		xinjiangongdan = xinjiangongdanService.selectView(new EntityWrapper<XinjiangongdanEntity>().eq("id", id));
        return R.ok().put("data", xinjiangongdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XinjiangongdanEntity xinjiangongdan = xinjiangongdanService.selectById(id);
		xinjiangongdan = xinjiangongdanService.selectView(new EntityWrapper<XinjiangongdanEntity>().eq("id", id));
        return R.ok().put("data", xinjiangongdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增新建工单")
    public R save(@RequestBody XinjiangongdanEntity xinjiangongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xinjiangongdan);
        xinjiangongdanService.insert(xinjiangongdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增新建工单")
    @RequestMapping("/add")
    public R add(@RequestBody XinjiangongdanEntity xinjiangongdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xinjiangongdan);
        xinjiangongdanService.insert(xinjiangongdan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改新建工单")
    public R update(@RequestBody XinjiangongdanEntity xinjiangongdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xinjiangongdan);
        xinjiangongdanService.updateById(xinjiangongdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除新建工单")
    public R delete(@RequestBody Long[] ids){
        xinjiangongdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
