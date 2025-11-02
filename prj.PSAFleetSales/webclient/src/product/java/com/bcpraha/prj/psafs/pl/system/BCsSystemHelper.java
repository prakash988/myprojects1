package com.bcpraha.prj.psafs.pl.system;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCsSystemHelper}
 * </p>
 * <p>
 * Description: Helper for system
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 16.5.2013 14:50:49
 * @version $Rev$
 */

@Component
public class BCsSystemHelper implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Autowired
	private BCiSystemFacade systemFacade;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	/**
	 * Gets all saleman area
	 * 
	 * @param aIsKamSalesArea Include kam sales area
	 * @return list which contains the salesman area
	 */
	public List<BCiKeyValueOTO<String, String>> getSalesAreaList(Boolean aIsKamSalesArea) {
		List<String> salesAreaNameList = systemFacade.getSalesAreaNameList(false, aIsKamSalesArea);
		List<BCiKeyValueOTO<String, String>> salesAreaList = new ArrayList<>();
		for (String name : salesAreaNameList) {
			BCiKeyValueOTO<String, String> keyValueOTO = systemTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), name, name);

			salesAreaList.add(keyValueOTO);
		}

		return salesAreaList;
	}

}
