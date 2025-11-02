package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisTreeFlatItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis tree flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.12.2023 10:41
 */
@BlTO
@PlTO
public interface BCiProtocolSolicitationAnalysisTreeFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of item
	 */
	BCcDataId getItemId();

	/**
	 * @return item name (ZoneManagerSalesArea/DealerSalesArea/Dealer/DealerPerson)
	 */
	String getItemName();

	/**
	 * @return the map with protocol solicitation analysis current discount flat cell value
	 */
	Map<BCcDataId, BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> getProtocolSolicitationAnalysisCurrentDiscountFlatCellValueMap();

	/**
	 * @return the map with protocol solicitation analysis data flat cell value
	 */
	Map<BCcDataId, Map<BCcDataId, BCiProtocolSolicitationAnalysisDataFlatCellValueOTO>> getProtocolSolicitationAnalysisDataFlatCellValueOTO();
}
