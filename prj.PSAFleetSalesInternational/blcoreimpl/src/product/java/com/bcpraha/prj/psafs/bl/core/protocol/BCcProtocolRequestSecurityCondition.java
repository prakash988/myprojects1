package com.bcpraha.prj.psafs.bl.core.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;

/**
 * <p>
 * Title: {@link BCcProtocolRequestSecurityCondition}
 * </p>
 * <p>
 * Description: protocol request security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/18/2020 4:44 PM
 */
public class BCcProtocolRequestSecurityCondition extends BCcGeneralMarketMandantSecurityCondition
		implements BCiProtocolRequestSecurityCondition {

	private final BCnProtocolLevel protocolLevel;
	private final Boolean isConfidential;
	private final List<BCcDataId> dealerIdList;
	private final List<BCnProtocolRequestType> protocolRequestTypeList;
	private final BCiProtocolRequestResponsibleUserCondition responsibleUserCondition;

	/**
	 * Constructs {@link BCcProtocolRequestSecurityCondition}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aProtocolLevel protocol level
	 * @param aDealerIdList dealer id
	 * @param aProtocolRequestTypeList protocol request type list
	 * @param aResponsibleUserCondition responsible user condition
	 */
	public BCcProtocolRequestSecurityCondition(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition) {
		super(aMarketMandantCondition);
		protocolLevel = aProtocolLevel;
		isConfidential = aIsConfidential;
		dealerIdList = aDealerIdList;
		protocolRequestTypeList = aProtocolRequestTypeList;
		responsibleUserCondition = aResponsibleUserCondition;
	}

	@Override
	public Boolean getIsConfidential() {
		return isConfidential;
	}

	@Override
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	@Override
	public List<BCcDataId> getDealerIdList() {
		return dealerIdList;
	}

	@Override
	public List<BCnProtocolRequestType> getProtocolRequestTypeList() {
		return protocolRequestTypeList;
	}

	@Override
	public BCiProtocolRequestResponsibleUserCondition getResponsibleUserCondition() {
		return responsibleUserCondition;
	}
}
