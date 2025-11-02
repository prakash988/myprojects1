package com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiOpportunityDataOTO}
 * </p>
 * <p>
 * Description: Opportunity relevant data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.09.2022 13:33
 */
@PlTO
public interface BCiOpportunityDataOTO extends BCiOutputDataObject {

	/**
	 * @return is opportunity supported
	 */
	boolean isOpportunitySupported();

	/**
	 * @return opportunity
	 */
	BCiKeyValueOTO<BCcDataId, String> getDefaultOpportunity();

	/**
	 * @return available opportunity list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableOpportunityList();

}
