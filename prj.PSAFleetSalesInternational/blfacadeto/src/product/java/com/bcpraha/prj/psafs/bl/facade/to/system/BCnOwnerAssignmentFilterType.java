package com.bcpraha.prj.psafs.bl.facade.to.system;

import java.util.stream.Stream;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCnOwnerAssignmentFilterType}
 * </p>
 * <p>
 * Description: Owner assignment overview filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.01.2022 10:56
 */
public enum BCnOwnerAssignmentFilterType implements BCiLocalizedEnumItem {
	/* HPTASK simon.kohout 05.01.2022 16:35  */
	KAM_USER_ROLE(
			"kamuserrole",
			BCrgPSAFSBundle.SYSTEM_ENUM_OWNERASSIGNMENTFILTERTYPE_KAMUSERROLE,
			BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER),
	ZM_USER_ROLE(
			"zmuserrole",
			BCrgPSAFSBundle.SYSTEM_ENUM_OWNERASSIGNMENTFILTERTYPE_ZMUSERROLE,
			BCnCustomerCareType.DEALER,
			BCnUserRole.NATIONAL_ZONE_MANAGER),
	F2M_USER_ROLE(
			"f2muserrole",
			BCrgPSAFSBundle.SYSTEM_ENUM_OWNERASSIGNMENTFILTERTYPE_F2MUSERROLE,
			BCnCustomerCareType.DEALER,
			BCnUserRole.NATIONAL_F2M_LEASER),

	KAM_DISTRICT(
			"kamdistrict",
			BCrgPSAFSBundle.SYSTEM_ENUM_OWNERASSIGNMENTFILTERTYPE_KAMDISTRICT,
			BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
			null),
	ZM_SALES_AREA(
			"zmsalesarea",
			BCrgPSAFSBundle.SYSTEM_ENUM_OWNERASSIGNMENTFILTERTYPE_ZMSALESAREA,
			BCnCustomerCareType.DEALER,
			null),
	F2M_SALES_AREA(
			"f2msalesarea",
			BCrgPSAFSBundle.SYSTEM_ENUM_OWNERASSIGNMENTFILTERTYPE_F2MSALESAREA,
			BCnCustomerCareType.DEALER,
			null);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCustomerCareType customerCareType;
	private final BCnUserRole userRole;

	BCnOwnerAssignmentFilterType(
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnCustomerCareType aCustomerCareType,
			BCnUserRole aUserRole) {
		text = aText;
		localizationKey = aLocalizationKey;
		customerCareType = aCustomerCareType;
		userRole = aUserRole;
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
	 * Resolve customer care user role b cn customer care user role.
	 *
	 * @param aUserRole the a user role
	 * @return the b cn customer care user role
	 */
	public static BCnOwnerAssignmentFilterType resolveDefaultFilter(BCnUserRole aUserRole) {
		return Stream.of(BCnOwnerAssignmentFilterType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getUserRole(), aUserRole))
				.findFirst()
				.orElse(null);
	}
}