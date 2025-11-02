package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCommonModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 15:02
 */
@PlTO
public interface BCiProtocolSolicitationCommonModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * @return is car pool
	 */
	boolean isCarPoolDataRefreshNeeded();

	/**
	 * @return is car model data reload needed
	 */
	boolean isCarModelDataRefreshNeeded();

	/**
	 * @return protocol solicitation selection applying permission level
	 */
	BCnPermissionLevel getProtocolSolicitationSelectionApplyingPermissionLevel();

	/**
	 * @return protocol solicitation car pool applying permission level
	 */
	BCnPermissionLevel getProtocolSolicitationCarPoolApplyingPermissionLevel();

	/**
	 * @return protocol solicitation car pool applying permission level
	 */
	BCnPermissionLevel getProtocolSolicitationCarModelApplyingPermissionLevel();

	/**
	 * @return protocol solicitation submitting permission level
	 */
	BCnPermissionLevel getProtocolSolicitationSubmittingPermissionLevel();

}
