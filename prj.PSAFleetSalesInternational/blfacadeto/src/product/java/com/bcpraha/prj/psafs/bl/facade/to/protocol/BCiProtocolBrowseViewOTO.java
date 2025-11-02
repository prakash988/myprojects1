package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 62 $
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiProtocolBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolItemOTO> {

	/* Action securities */

	/**
	 * @return problems that prevents to protocol creation
	 */
	List<String> getProtocolCreationProblemList();

	/**
	 * Indicates whether a new protocol can be created or not
	 *
	 * @return permission level for the protocol creation
	 */
	BCnPermissionLevel getProtocolCreationPermissionLevel();

	/**
	 * @return problems that prevents to protocol mass creation for customer
	 */
	List<String> getCustomerProtocolMassCreationProblemList();

	/**
	 * Indicates whether a new mass protocol creation for customer can be created or not
	 *
	 * @return permission level for the protocol mass creation for customer
	 */
	BCnPermissionLevel getCustomerProtocolMassCreationPermissionLevel();

	/**
	 * Indicates whether a new protocol solicitation can be created or not
	 *
	 * @return permission level for the protocol solicitation creation
	 */
	BCnPermissionLevel getProtocolSolicitationCreationPermissionLevel();

	/**
	 * @return the permission level for the protocol list exporting
	 */
	BCnPermissionLevel getProtocolListExportPermissionLevel();

	/**
	 * @return permission level for report generation
	 */
	BCnPermissionLevel getProtocolCarModelOverlappingReportGenerationPermissionLevel();

}
