package com.bcpraha.prj.psafs.bl.common.customer;

import java.util.stream.Stream;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCnCustomerCareUserRole}
 * </p>
 * <p>
 * Description: Customer care user role
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.03.2021 12:15
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerCareUserRole implements BCiLocalizedEnumItem {

	KAM(
			"KAM",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCAREUSERROLE_KAM,
			BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER,
			BCnOwnerAreaType.KEY_ACCOUNT_MANAGER),
	ZM("ZM", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCAREUSERROLE_ZM,
			BCnCustomerCareType.DEALER,
			BCnUserRole.NATIONAL_ZONE_MANAGER,
			BCnOwnerAreaType.ZONE_MANAGER),
	F2M(
			"F2M",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCAREUSERROLE_F2M,
			BCnCustomerCareType.DEALER,
			BCnUserRole.NATIONAL_F2M_LEASER,
			BCnOwnerAreaType.F2M);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCustomerCareType customerCareType;
	private final BCnUserRole userRole;
	private final BCnOwnerAreaType ownerAreaType;

	BCnCustomerCareUserRole(
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnCustomerCareType aCustomerCareType,
			BCnUserRole aUserRole, BCnOwnerAreaType aOwnerAreaType) {
		text = aText;
		localizationKey = aLocalizationKey;
		customerCareType = aCustomerCareType;
		userRole = aUserRole;
		ownerAreaType = aOwnerAreaType;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Gets customer care type.
	 *
	 * @return the customer care type
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * Gets user role.
	 *
	 * @return the user role
	 */
	public BCnUserRole getUserRole() {
		return userRole;
	}

	/**
	 * @return area type
	 */
	public BCnOwnerAreaType getOwnerAreaType() {
		return ownerAreaType;
	}

	/**
	 * Resolve customer care user role b cn customer care user role.
	 *
	 * @param aUserRole the a user role
	 * @return the b cn customer care user role
	 */
	public static BCnCustomerCareUserRole resolveCustomerCareUserRole(BCnUserRole aUserRole) {
		return Stream.of(BCnCustomerCareUserRole.values())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getUserRole(), aUserRole))
				.findFirst()
				.orElse(null);
	}
}