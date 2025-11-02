package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;

/**
 * <p>
 * Title: {@link BCcProtocolTypeTestParameter}
 * </p>
 * <p>
 * Description: protocol type test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2020 1:15 PM
 */
public class BCcProtocolTypeTestParameter implements BCiProtocolTypeTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId protocolTypeId;
	private final String protocolTypeName;
	private final BCnProtocolLevel protocolLevel;
	private final BCnProtocolSalesType protocolSalesType;
	private final BCcFilterBinaryCondition<?> protocolTypeFilterCondition;
	private final Integer expectedProtocolTypeCount;
	private final BCiProtocolTypeExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolTypeTestParameter}
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aProtocolTypeId protocol type id
	 * @param aProtocolTypeName promo type name
	 * @param aProtocolLevel protocol level
	 * @param aProtocolSalesType protocol sales type
	 * @param aProtocolTypeFilterCondition protocol type filter condition
	 * @param aExpectedProtocolTypeCount expected protocol type count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolTypeTestParameter(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aProtocolTypeId,
			String aProtocolTypeName,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCcFilterBinaryCondition<?> aProtocolTypeFilterCondition,
			Integer aExpectedProtocolTypeCount,
			BCiProtocolTypeExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		mandantId = aMandantId;
		protocolTypeId = aProtocolTypeId;
		protocolTypeName = aProtocolTypeName;
		protocolLevel = aProtocolLevel;
		protocolSalesType = aProtocolSalesType;
		protocolTypeFilterCondition = aProtocolTypeFilterCondition;
		expectedProtocolTypeCount = aExpectedProtocolTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
	}

	@Override
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	@Override
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	@Override
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolTypeFilterCondition() {
		return protocolTypeFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolTypeCount() {
		return expectedProtocolTypeCount;
	}

	@Override
	public BCiProtocolTypeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
