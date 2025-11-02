package com.bcpraha.prj.psafs.bl.facade.protocol.opportunity;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCigdOpportunityDataOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;

/**
 * <p>
 * Title: {@link BCcOpportunityTOHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2022 12:01
 */
@Service
public class BCcOpportunityTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiOpportunityDataOTO}
	 *
	 * @param aOpportunityDataOTO TO to fill
	 * @param aIsOpportunitySupported is opportunity supported
	 * @param aAvailableOpportunityList available opportunity list
	 * @return filled TO
	 */
	public BCigdOpportunityDataOTO fillOpportunityDataOTO(
			BCigdOpportunityDataOTO aOpportunityDataOTO,
			boolean aIsOpportunitySupported,
			List<BCiKeyValueOTO<BCcDataId, String>> aAvailableOpportunityList) {

		aOpportunityDataOTO.setDefaultOpportunity(null);
		aOpportunityDataOTO.setOpportunitySupported(aIsOpportunitySupported);
		aOpportunityDataOTO.setAvailableOpportunityList(aAvailableOpportunityList);

		return aOpportunityDataOTO;
	}

	/**
	 * {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aOpportunityEO opportunity
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillOpportunityKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcOpportunityEO aOpportunityEO) {
		fillKeyValueOTO(
				aKeyValueOTO,
				aOpportunityEO.getOpportunityId(),
				StringUtils.isEmpty(aOpportunityEO.getOpportunityName())
						? aOpportunityEO.getOpportunityCode()
						: aOpportunityEO.getOpportunityName() + " (" + aOpportunityEO.getOpportunityCode() + ")");
		return aKeyValueOTO;
	}

}
