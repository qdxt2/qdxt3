package com.entity.view;

import com.entity.GouwushangchengEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 购物商城
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-07 19:06:44
 */
@TableName("gouwushangcheng")
public class GouwushangchengView  extends GouwushangchengEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public GouwushangchengView(){
	}
 
 	public GouwushangchengView(GouwushangchengEntity gouwushangchengEntity){
 	try {
			BeanUtils.copyProperties(this, gouwushangchengEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
