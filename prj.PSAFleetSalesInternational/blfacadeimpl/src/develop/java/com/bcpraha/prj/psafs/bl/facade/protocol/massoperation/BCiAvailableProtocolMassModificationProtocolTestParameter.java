package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolMassModificationProtocolTestParameter}
 * </p>
 * <p>
 * Description: Available Protocol Mass Modification Protocol Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 26.04.2024 14:57
 */
/* HPTASK simon.kohout 20.05.2024 12:38 do we need this specialized parameter? */
public interface BCiAvailableProtocolMassModificationProtocolTestParameter
		extends BCiExpectedExceptionsProvider<BCcAvailableProtocolMassModificationProtocolExpectedExceptions> {

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return expected browse view item count
	 */
	Integer getExpectedAvailableProtocolCount();

	/**
	 * @return expected protocol modification descriptor item count
	 */
	Integer getExpectedProtocolModificationDescriptorItemCount();

	/**
	 * @return expected Inverted Protocol Modification Descriptor Item Count
	 */
	Long getExpectedInvertedProtocolModificationDescriptorItemCount();


}
