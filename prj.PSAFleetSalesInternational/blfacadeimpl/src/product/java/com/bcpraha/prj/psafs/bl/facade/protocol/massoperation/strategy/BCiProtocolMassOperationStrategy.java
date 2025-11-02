package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.List;

import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationStrategy}
 * </p>
 * <p>
 * Description: Protocol mass operation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2024 13:13
 */
public interface BCiProtocolMassOperationStrategy {

	/**
	 * Generates operation name for a new mass operation
	 *
	 * @param aModificationContext modification context
	 * @param aMarketEO market EO
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @return operation name
	 */
	String generateProtocolMassOperationName(
			BCcDataModificationContext aModificationContext,
			BCcMarketEO aMarketEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO);

	/**
	 * @param aProtocolMassOperation protocol mass operation
	 * @return is data changed
	 */
	boolean recalculateProtocolMassOperationBasicData(BCcProtocolMassOperationEO aProtocolMassOperation);

	/**
	 * Resolves available execution mode list
	 *
	 * @param aProtocolMassOperationEO protocol mass operation EO
	 * @return available execution mode list
	 */
	List<BCnProtocolMassOperationExecutionMode> resolveAvailableExecutionModeList(BCcProtocolMassOperationEO aProtocolMassOperationEO);

	/**
	 * @param aProtocolMassOperationEO protocol mass operation EO
	 * @param aExecutionMode execution mode
	 * @param aConfirmedMessageCodeList confirmed message code list
	 * @return handle protocol mass operation execution skippable messages
	 */
	BCiProtocolMassOperationExecutionResultOTO resolveProtocolMassOperationExecutionResult(
			BCcProtocolMassOperationEO aProtocolMassOperationEO, BCnProtocolMassOperationExecutionMode aExecutionMode,
			List<String> aConfirmedMessageCodeList);

	/**
	 * @return immediate execution protocol update message code
	 */
	String getForceExecutionMessageCode();

}
