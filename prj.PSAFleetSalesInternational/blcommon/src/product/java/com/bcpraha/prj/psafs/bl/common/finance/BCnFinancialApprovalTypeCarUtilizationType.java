package com.bcpraha.prj.psafs.bl.common.finance;

import java.util.Set;
import java.util.stream.Stream;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalTypeCarUtilizationType}
 * </p>
 * <p>
 * Description: Car utilization type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:17
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalTypeCarUtilizationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	ALL(
			"A",
			"ALL",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALTYPECARUTILIZATIONTYPE_ALL,
			Set.of(BCnCarUtilizationType.PASSENGER_CAR, BCnCarUtilizationType.COMMERCIAL_CAR)),
	PASSENGER_CAR(
			"P",
			"Pasenger carr",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALTYPECARUTILIZATIONTYPE_PASSEN,
			Set.of(BCnCarUtilizationType.PASSENGER_CAR)),
	COMMERCIAL_CAR(
			"C",
			"Commercial car",
			BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALTYPECARUTILIZATIONTYPE_COMMER,
			Set.of(BCnCarUtilizationType.COMMERCIAL_CAR));

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final Set<BCnCarUtilizationType> carUtilizationTypeSet;

	BCnFinancialApprovalTypeCarUtilizationType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			Set<BCnCarUtilizationType> aCarUtilizationTypeSet) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		carUtilizationTypeSet = aCarUtilizationTypeSet;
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
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return car utilization type set
	 */
	public Set<BCnCarUtilizationType> getCarUtilizationTypeSet() {
		return carUtilizationTypeSet;
	}

	/**
	 * @param aCarUtilizationType car utilization type
	 * @return financial car utilization type
	 */
	public static BCnFinancialApprovalTypeCarUtilizationType resolveFinancialApprovalTypeCarUtilizationType(BCnCarUtilizationType aCarUtilizationType) {
		BCnFinancialApprovalTypeCarUtilizationType carUtilizationType = Stream.of(values()).filter(e -> e.getCarUtilizationTypeSet().size()
				== 1).filter(e -> e.getCarUtilizationTypeSet().contains(aCarUtilizationType)).findFirst().orElse(null);
		return carUtilizationType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalTypeCarUtilizationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalTypeCarUtilizationType.values(), aItemCode);
	}

}