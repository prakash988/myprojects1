package com.bcpraha.prj.psafs.bl.common.grid;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridLocation;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnGridLocation}
 * </p>
 * <p>
 * Description: All registered application grid locations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 550 $
 * @date 20.2.2013 10:45:14
 */

/* HPTASK simon.kohout 05.12.2017 14:29 This is used only for ExtJS4 metadata  */
@Deprecated
@PlEnum(generateConstants = true)
public enum BCnGridLocation implements BCiGridLocation {

	/* @formatter:off */
	// default configuration is persistent in a storage
	NEWS_GRID("News grid location", BCnNewsGridViewType.class),
	DEALER_GRID("Dealer grid location", BCnDealerGridViewType.class),
	DEALER_PERSON_GRID("Dealer's person grid location", BCnDealerPersonGridViewType.class),
	DEALER_DOCUMENT_GRID("Dealer's document grid location", BCnDealerDocumentGridViewType.class),
	CUSTOMER_GRID("Customer grid location", BCnCustomerGridViewType.class),
	CUSTOMER_DOCUMENT_GRID("Customer document grid location", BCnCustomerDocumentGridViewType.class),
	CUSTOMER_PERSON_GRID("Customer person grid location", BCnCustomerPersonGridViewType.class),
	CUSTOMER_CONTRACT_GRID("Customer contract grid location", BCnCustomerContractGridViewType.class),
	CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE("Customer contract employee certificate", BCnCustomerContractEmployeeCertificateGridViewType.class),
	CUSTOMER_INTEREST_GRID("Customer interest grid location", BCnCustomerInterestGridViewType.class),
	CUSTOMER_SELECTION_GRID("Customer selection grid location", BCnCustomerSelectionGridViewType.class),
	CUSTOMER_SELECTION_MEMBER_GRID("Customer selection member grid location", BCnCustomerSelectionMemberGridViewType.class),
	CUSTOMER_USER_GRID("Customer user grid location", BCnCustomerUserGridViewType.class),
	CUSTOMER_PERFORMANCE_GRID("Customer performance grid location", BCnCustomerPerformanceGridViewType.class),
	TASK_GRID("Task grid location", BCnTaskGridViewType.class),
	CONTACT_GRID("Contact grid location", BCnContactGridViewType.class),
	USER_GRID("User grid location", BCnUserGridViewType.class),
	CAR_BONUS_APPLICATION_GRID("Car bonus application grid location", BCnCarBonusApplicationGridViewType.class),
	EXTERNAL_SYSTEM_LOG_GRID("External system log grid location", BCnExternalSystemLogGridViewType.class);

  /* @formatter:on */

	private final String text;
	private final Class<? extends BCiGridViewType> viewTypeClass;

	/**
	 * @param aText the text
	 * @param aViewTypeClass when this value is set to <code>null</code>, it is expected, that a
	 * 		required grid configuration is persisted in a storage under the name of this constant.
	 * 		When this constant represents only an application configuration based upon another
	 * 		persisted one, set here such constant.
	 */
	BCnGridLocation(String aText, Class<? extends BCiGridViewType> aViewTypeClass) {
		this.text = aText;
		this.viewTypeClass = aViewTypeClass;
	}

	@Override
	public String getText() {
		return this.text;
	}

	@Override
	public String getName() {
		return this.name();
	}

	@Override
	public String getProgramCode() {
		return this.name();
	}

	@Override
	public Class<? extends BCiGridViewType> getViewTypeClass() {
		return this.viewTypeClass;
	}

}
