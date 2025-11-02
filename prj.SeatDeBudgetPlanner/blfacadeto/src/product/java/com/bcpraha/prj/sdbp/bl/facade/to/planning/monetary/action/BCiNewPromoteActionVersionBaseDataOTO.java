package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiNewPromoteActionVersionBaseDataOTO}
 * </p>
 * <p>
 * Description: New promote action data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2020 12:05
 */
@PlTO
public interface BCiNewPromoteActionVersionBaseDataOTO extends BCiPromoteActionVersionBaseDataOTO {

	/**
	 * @return promote action plan version list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionVersionInfoItemOTO> getPromoteActionVersionInfoList();

	/**
	 * @return planning year modification permission level
	 */
	BCnPermissionLevel getPlanningYearModificationPermissionLevel();

	/**
	 * @return promote action car brand modification permission level
	 */
	BCnPermissionLevel getPromoteActionCarBrandModificationPermissionLevel();

	/**
	 * @return promote action type modification permission level
	 */
	BCnPermissionLevel getPromoteActionTypeModificationPermissionLevel();

	/**
	 * @return data source type modification permission level
	 */
	BCnPermissionLevel getDataSourceTypeModificationPermissionLevel();

	/**
	 * @return sale type modification PermissionLevel
	 */
	BCnPermissionLevel getSaleTypeModificationPermissionLevel();

}
