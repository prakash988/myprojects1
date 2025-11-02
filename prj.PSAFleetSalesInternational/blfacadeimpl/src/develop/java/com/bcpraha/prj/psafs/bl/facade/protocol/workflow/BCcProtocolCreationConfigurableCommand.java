package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCcProtocolCreationConfigurableCommand}
 * </p>
 * <p>
 * Description: Protocol configurable creation step implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2020 12:00 AM
 */
public class BCcProtocolCreationConfigurableCommand extends BCcProtocolCreationCommand {

	private final BCcDataId customerId;
	private final BCcDataId mandantId;
	private final BCcDataId protocolOwnerAreaId;
	private final Date validSince;
	private final Date validUntil;
	private final BCcDataId protocolTypeId;
	private final List<BCcDataId> promoCodeList;
	private final BCnProtocolState protocolState;
	private final BCnProtocolResponsibleUserGroup protocolResponsibleUserGroup;

	/**
	 * Constructs {@link BCcProtocolCreationConfigurableCommand}
	 *
	 * @param aCustomerId ...
	 * @param aMandantId ...
	 * @param aProtocolOwnerAreaId ...
	 * @param aValidSince ...
	 * @param aValidUntil ...
	 * @param aProtocolTypeId ...
	 * @param aPromoCodeList ...
	 * @param aProtocolState ...
	 * @param aProtocolResponsibleUserGroup ...
	 */
	public BCcProtocolCreationConfigurableCommand(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolOwnerAreaId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aProtocolTypeId,
			List<BCcDataId> aPromoCodeList,
			BCnProtocolState aProtocolState,
			BCnProtocolResponsibleUserGroup aProtocolResponsibleUserGroup) {

		customerId = aCustomerId;
		mandantId = aMandantId;
		protocolOwnerAreaId = aProtocolOwnerAreaId;
		validSince = aValidSince;
		validUntil = aValidUntil;
		protocolTypeId = aProtocolTypeId;
		promoCodeList = aPromoCodeList;
		protocolState = aProtocolState;
		protocolResponsibleUserGroup = aProtocolResponsibleUserGroup;
	}

	@Override
	public BCcDataId provideCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId provideMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId provideProtocolOwnerAreaId() {
		return protocolOwnerAreaId;
	}

	@Override
	public Date provideValidSince() {
		return validSince;
	}

	@Override
	public Date provideValidUntil() {
		return validUntil;
	}

	@Override
	public BCcDataId provideProtocolTypeId() {
		return protocolTypeId;
	}

	@Override
	public List<BCcDataId> providePromoCodeList() {
		return promoCodeList;
	}

	@Override
	public BCnProtocolState provideProtocolState() {
		return protocolState;
	}

	@Override
	public BCnProtocolResponsibleUserGroup provideProtocolResponsibleUserGroup() {
		return protocolResponsibleUserGroup;
	}
}














