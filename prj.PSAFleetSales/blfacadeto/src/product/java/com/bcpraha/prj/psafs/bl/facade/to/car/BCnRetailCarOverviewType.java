package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnRetailCarOverviewType}
 * </p>
 * <p>
 * Description: Retail car overview type.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 29.3.2013 15:19:36
 * @version $Rev: 342 $
 */
@PlEnum(generateConstants = true)
public enum BCnRetailCarOverviewType implements BCiLocalizedEnumItem {

	/* @formatter:off */
	MANDANT("Mandant", BCrgPSAFSBundle.CAR_ENUM_RETAILCAROVERVIEW_MANDANT), 
	REGION("Region", BCrgPSAFSBundle.CAR_ENUM_RETAILCAROVERVIEW_REGION), 
	DEALER("Dealer", BCrgPSAFSBundle.CAR_ENUM_RETAILCAROVERVIEW_DEALER); 
	/* @formatter:on */

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnRetailCarOverviewType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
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

}
