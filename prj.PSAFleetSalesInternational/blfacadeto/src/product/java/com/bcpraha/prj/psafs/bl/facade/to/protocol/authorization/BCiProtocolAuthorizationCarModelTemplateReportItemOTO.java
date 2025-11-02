package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationCarModelTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: protocol authorization car model template report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/20/2021 12:33 PM
 */
public interface BCiProtocolAuthorizationCarModelTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the protocol authorization car model id
	 */
	BCcDataId getProtocolAuthorizationCarModelId();

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the car line name
	 */
	@NotNull
	String getCarLineName();

	/**
	 * @return the car line code
	 */
	String getCarLineCode();

	/**
	 * @return the car utilization
	 */
	String getCarUtilization();

	/**
	 * @return the list with discount values
	 */
	List<BCiProtocolAuthorizationRestrictionTemplateReportItemOTO> getRestrictionValueList();
}
