package com.bcpraha.prj.sdbp.pl.system;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdbp.bl.facade.system.BCiEnumFacade;

/**
 * <p>
 * Title: {@link BCcSystemJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vivek.gn
 * @date 8/5/2019 12:45 PM
 */
@Controller
@RequestMapping("system")
public class BCcSystemJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiEnumFacade enumFacade;

	/**
	 * Load data for combobox type of enum. Every enum that is to be processed by this method has to
	 * be registered in BCcEnumFacade!
	 *
	 * @param aModelMap map with output data
	 * @param aEnumName name of the enum
	 */
	@RequestMapping(value = "/readEnumDataList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void loadEnumCombo(ModelMap aModelMap, @RequestParam(value = "enumName", required = true) String aEnumName) {
		List<BCiLocalizedEnumOTO> resultDataList = enumFacade.getEnumPropertiesList(aEnumName);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}
}
