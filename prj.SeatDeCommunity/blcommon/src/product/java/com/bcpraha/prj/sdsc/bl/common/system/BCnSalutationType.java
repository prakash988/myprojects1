package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.lib.customer.seatde.sso.BCsSeatdeSsoServiceConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSalutationType}
 * </p>
 * <p>
 * Description: Types of the salutation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 13.12.2010 16:35:06
 * @version $Rev: 2962 $
 */
public enum BCnSalutationType implements BCiPersistentItem<String> {

	MR("M", "Herr", BCsSeatdeSsoServiceConsts.SALUTATION_MR),
	MS("S", "Frau", BCsSeatdeSsoServiceConsts.SALUTATION_MS),
	MRS("R", "Frau", BCsSeatdeSsoServiceConsts.SALUTATION_MRS),
	COMPANY("C", "Firma", BCsSeatdeSsoServiceConsts.SALUTATION_COMPANY),
	FAMILY("F", "Familie", BCsSeatdeSsoServiceConsts.SALUTATION_FAMILY),
	MR_AND_MRS("A", "Herr and Frau", BCsSeatdeSsoServiceConsts.SALUTATION_MR_AND_MRS);

	private final String itemCode;
	private final String text;
	private final int externalSsoSalutationType;

	BCnSalutationType(String aItemCode, String aText, int aExternalSsoSalutationType) {
		itemCode = aItemCode;
		text = aText;
		externalSsoSalutationType = aExternalSsoSalutationType;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * @return the externalSsoSalutationType
	 */
	public int getExternalSsoSalutationType() {
		return externalSsoSalutationType;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return Item by code
	 */
	public static BCnSalutationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalutationType.values(), aItemCode);
	}

	/**
	 * Finds item according to the external SSO salutation type
	 * 
	 * @param aExternalSsoSalutationType external SSO salutation type
	 * @return Item by external SSO salutation type
	 */
	public static BCnSalutationType findItem(int aExternalSsoSalutationType) {
		for (BCnSalutationType locSalutationType : BCnSalutationType.values()) {
			if (locSalutationType.getExternalSsoSalutationType() == aExternalSsoSalutationType) {
				return locSalutationType;
			}
		}
		return null;
	}

}
