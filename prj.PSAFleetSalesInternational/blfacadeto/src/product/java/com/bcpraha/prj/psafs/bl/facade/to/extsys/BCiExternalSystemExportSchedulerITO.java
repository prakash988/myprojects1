package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemExportSchedulerITO}
 * </p>
 * <p>
 * Description: External system export scheduler ITO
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
public interface BCiExternalSystemExportSchedulerITO extends BCiInputDataObject {

	/**
	 * @return export type
	 */
	@NotNull
	BCnExternalSystemExportType getExportType();

	/**
	 * @return market id
	 */
	@NotNull
	BCcDataId getMarketId();

	/**
	 * @return mandant list
	 */
	List<BCcDataId> getMandantList();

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

}
