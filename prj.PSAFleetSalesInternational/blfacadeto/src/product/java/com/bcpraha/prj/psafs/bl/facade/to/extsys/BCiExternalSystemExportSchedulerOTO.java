package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemExportSchedulerOTO}
 * </p>
 * <p>
 * Description: External system export scheduler OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.02.2021 11:33
 */
@PlTO
public interface BCiExternalSystemExportSchedulerOTO extends BCiOutputDataObject {

	/**
	 * @return export type
	 */
	BCnExternalSystemExportType getExportType();

	/**
	 * @return market key value OTO
	 */
	@ValidTO
	BCiKeyValueOTO<BCcDataId, String> getMarket();

	/**
	 * @return mandant list
	 */
	@NotNull
	@ValidTO
	List<BCiMandantKeyValueOTO> getMandantList();

	/**
	 * @return only active or approved protocols included
	 */
	boolean isOnlyActiveOrApprovedProtocolsIncluded();

	/**
	 * @return export full customer hierarchy
	 */
	boolean isExportFullCustomerHierarchy();

	/**
	 * @return include historic customer relations
	 */
	boolean isIncludeHistoricCustomerRelations();

	/**
	 * @return permission for market field
	 */
	BCnPermissionLevel getMarketFieldPermissionLevel();

	/**
	 * @return mandant field permission level
	 */
	BCnPermissionLevel getMandantFieldPermissionLevel();

}
