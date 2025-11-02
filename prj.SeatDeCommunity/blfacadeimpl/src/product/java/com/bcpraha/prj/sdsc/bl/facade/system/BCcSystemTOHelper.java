package com.bcpraha.prj.sdsc.bl.facade.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCigdSalesmanContextSelectionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCigdSalesmanContextSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCigdSystemMessageOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcSystemTOHelper}
 * </p>
 * <p>
 * Description: System TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 78 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSystemTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSalesmanContextSelectionContextDataOTO}
	 *
	 * @param aSalesmanContextSelectionContextDataOTO TO to fill
	 * @param aCompetitionEO the competition EO
	 * @return Filled OTO
	 */
	public BCigdSalesmanContextSelectionContextDataOTO fillSalesmanContextSelectionContextDataOTO(
			BCigdSalesmanContextSelectionContextDataOTO aSalesmanContextSelectionContextDataOTO,
			BCcCompetitionEO aCompetitionEO) {

		aSalesmanContextSelectionContextDataOTO.setCompetitionId(aCompetitionEO != null ? aCompetitionEO.getCompetitionId() : null);

		return aSalesmanContextSelectionContextDataOTO;
	}

	/**
	 * Fills {@link BCiSalesmanContextSelectionDataOTO}
	 *
	 * @param aSalesmanContextSelectionDataOTO TO to fill
	 * @param aSalesmanEO salesman EO
	 * @param aSalesmanGroupDefinitionEO salesman group definition EO
	 * @return Filled TO
	 */
	public BCigdSalesmanContextSelectionDataOTO fillSalesmanContextSelectionDataOTO(
			BCigdSalesmanContextSelectionDataOTO aSalesmanContextSelectionDataOTO,
			BCcSalesmanEO aSalesmanEO,
			BCcSalesmanGroupDefinitionEO aSalesmanGroupDefinitionEO) {

		BCiKeyValueOTO<BCcDataId, String> salesmanKeyValueOTO = null;
		if (aSalesmanEO != null) {
			salesmanKeyValueOTO = fillSalesmanKeyValueOTO(new BCcgdKeyValueOTO<>(), aSalesmanEO);
		}

		aSalesmanContextSelectionDataOTO.setSalesman(salesmanKeyValueOTO);
		aSalesmanContextSelectionDataOTO.setSalesmanGroupDefinitionName(
				aSalesmanGroupDefinitionEO != null ? aSalesmanGroupDefinitionEO.getSalesmanGroupName() : null);

		return aSalesmanContextSelectionDataOTO;
	}

	/**
	 * Fills {@link BCiSystemMessageOTO}
	 *
	 * @param aSystemMessageOTO TO to fill
	 * @param aSystemMessageEO system message
	 * @return Filled TO
	 */
	public BCigdSystemMessageOTO fillSystemMessageOTO(BCigdSystemMessageOTO aSystemMessageOTO, BCcSystemMessageEO aSystemMessageEO) {
		aSystemMessageOTO.setSystemMessageId(aSystemMessageEO.getSystemMessageId());
		aSystemMessageOTO.setSystemMessageCode(aSystemMessageEO.getSystemMessageCode());

		return aSystemMessageOTO;
	}

}
