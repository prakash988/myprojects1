package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;

/**
 * <p>
 * Title: {@link BCnC1stRequestType}
 * </p>
 * <p>
 * Description: Customer type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2021 17:13
 */
public enum BCnC1stRequestType implements BCiPersistentItem<String> {
	HOME("FleetSalesHome", "Home", null),
	CUSTOMER("FleetSalesCustomer", "Customer", null),
	PROTOCOL_SOLICITATION("FleetSalesSolicitation", "Solicitation", null),
	NEW_PROTOCOL("NewNegotiation", "New protocol", BCnOpportunityType.NEW_PROTOCOL),
	PROTOCOL_RENEWAL("Renewal", "Protocol renewal", BCnOpportunityType.PROTOCOL_RENEWAL),
	PROTOCOL_EXTENSION("ContractExtension", "Protocol extension", BCnOpportunityType.PROTOCOL_EXTENSION),
	PROTOCOL_CHANGE_REQUEST("ChangeRequest", "Change request", BCnOpportunityType.PROTOCOL_CHANGE_REQUEST);

	private final String itemCode;
	private final String text;
	private final BCnOpportunityType opportunityType;

	BCnC1stRequestType(String aItemCode, String aText, BCnOpportunityType aOpportunityType) {
		itemCode = aItemCode;
		text = aText;
		opportunityType = aOpportunityType;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return opportunity type
	 */
	public BCnOpportunityType getOpportunityType() {
		return opportunityType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnC1stRequestType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnC1stRequestType.values(), aItemCode);
	}
}
