package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationStrategy}
 * </p>
 * <p>
 * Description: Protocol mass creation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2024 15:16
 */
public interface BCiProtocolMassCreationStrategy extends BCiProtocolMassOperationStrategy {

	/**
	 * Protocol mass creation context
	 *
	 * @param aProtocolCreationDescriptorEO protocol creation descriptor
	 * @return protocol mass creation context
	 */
	BCiProtocolMassCreationContext resolveProtocolMassCreationContext(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	/**
	 * @param aSessionUser session users
	 * @param aModificationContext modification context
	 * @param aProtocolCreationDescriptorList protocol creation descriptor list
	 * @return data changed
	 */
	boolean recalculateMassOperationDescriptors(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList);

	/**
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aProtocolCreationDescriptorList protocol creation descriptor list
	 */
	void executeProtocolCreation(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList);

	interface BCiProtocolMassCreationContext {

		/**
		 * @return protocol mass operation id
		 */
		BCcDataId getProtocolMassOperationId();

		/**
		 * @return market mandant id
		 */
		BCcDataId getMarketMandantId();

		/**
		 * @return customer id
		 */
		BCcDataId getCustomerId();

		/**
		 * @return customer national ident
		 */
		String getCustomerNationalIdent();

		/**
		 * @return protocol type id
		 */
		BCcDataId getProtocolTypeId();

		/**
		 * @return is valid context for execution
		 */
		boolean isValid();

	}

}
