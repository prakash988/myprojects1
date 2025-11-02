package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationStrategy}
 * </p>
 * <p>
 * Description: Protocol mass modification strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2024 13:14
 */
public interface BCiProtocolMassModificationStrategy extends BCiProtocolMassOperationStrategy {


	/**
	 * Validates the protocol mass operation data and return the localized message for each validation
	 *
	 * @param aProtocolMassOperation protocol mass operation
	 * @return message OTO
	 */
	BCiMessageOTO validateProtocolMassOperationForExecution(BCcProtocolMassOperationEO aProtocolMassOperation);

	/**
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aProtocolModificationDescriptorEO protocol modification descriptor
	 */
	void executeProtocolModification(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO);

	/**
	 * Updates protocol mass modification data consistency state
	 *
	 * @param aProtocolModificationDescriptorEO protocol mass modification consistency state
	 * @return is state updated
	 */
	boolean updateProtocolMassModificationDataConsistencyState(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO);

	/**
	 * Updates protocol modification descriptor related data
	 *
	 * @param aProtocolModificationDescriptorEO protocol modification descriptor EO
	 */
	void updateProtocolModificationDescriptorStatisticsData(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO);

}
