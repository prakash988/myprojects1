package com.bcpraha.prj.psafs.bl.facade.car;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentDescriptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;

/**
 * <p>
 * Title: {@link BCcCarTOHelper}
 * </p>
 * <p>
 * Description: Car TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.03.2023 15:43
 */
@Component
public class BCcCarTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCarPoolSegmentItemOTO}
	 *
	 * @param aCarPoolSegmentItemOTO TO to fill
	 * @param aCarSegmentEO car segment EO
	 * @param aCarSegmentDescriptionEO car segment description
	 * @return Filled OTO
	 */
	public BCigdCarPoolSegmentItemOTO fillCarPoolSegmentItemOTO(
			BCigdCarPoolSegmentItemOTO aCarPoolSegmentItemOTO,
			BCcCarSegmentEO aCarSegmentEO,
			BCcCarSegmentDescriptionEO aCarSegmentDescriptionEO) {

		String title;
		if (aCarSegmentDescriptionEO != null && StringUtils.isNotEmpty(aCarSegmentDescriptionEO.getCarSegmentDescription())) {
			title = aCarSegmentDescriptionEO.getCarSegmentDescription();
		}
		else {
			title = aCarSegmentEO.getCarSegmentName();
		}
		String tooltip;
		if (aCarSegmentDescriptionEO != null && StringUtils.isNotEmpty(aCarSegmentDescriptionEO.getCarModels())) {
			tooltip = aCarSegmentDescriptionEO.getCarModels();
		}
		else {
			tooltip = title;
		}

		aCarPoolSegmentItemOTO.setCarSegmentId(aCarSegmentEO.getCarSegmentId());
		aCarPoolSegmentItemOTO.setCarSegmentTitle(title);
		aCarPoolSegmentItemOTO.setCarSegmentTooltip(tooltip);

		return aCarPoolSegmentItemOTO;
	}

}
