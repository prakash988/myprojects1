package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisTreeItemType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisTreeItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis tree item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.12.2023 16:53
 */
@BlTO
@PlTO /* (idProperty = "itemId") itemId is not unique in the whole tree. The client will generate it's own identifier */
public interface BCiProtocolSolicitationAnalysisTreeItemOTO
		extends BCiProtocolSolicitationAnalysisCommonItemOTO, BCiTreeItemOTO<BCiProtocolSolicitationAnalysisTreeItemOTO> {

	/**
	 * @return item id
	 */
	BCcDataId getItemId();

	/**
	 * @return item name
	 */
	String getItemName();

	/**
	 * @return item type
	 */
	BCnProtocolSolicitationAnalysisTreeItemType getItemType();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

}
