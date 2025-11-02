package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarPoolDataOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation car pool data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 11:41
 */
@PlTO
public interface BCiProtocolSolicitationCarPoolDataOTO extends BCiOutputDataObject {

	/**
	 * @return car pool data source
	 */
	@Nullable(false)
	BCnProtocolSolicitationCarPoolType getCarPoolType();

	/**
	 * @return available car pool data sources
	 */
	List<BCnProtocolSolicitationCarPoolType> getAvailableCarPoolTypeList();

	/**
	 * @return car pool segment list
	 */
	@Valid
	List<BCiProtocolSolicitationCarPoolSegmentItemOTO> getCarPoolSegmentList();

	/**
	 * @return total car count
	 */
	Integer getTotalCarCount();

	/**
	 * @return car pool description list
	 */
	@Valid
	List<BCiProtocolSolicitationCarPoolDescriptionOTO> getCarPoolDescriptionList();

	/**
	 * @return protocol solicitation car pool modification permission level
	 */
	BCnPermissionLevel getProtocolSolicitationCarPoolModificationPermissionLevel();

}
