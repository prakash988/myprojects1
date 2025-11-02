package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Objects;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalSystemMandantDataConfigurationKey}
 * </p>
 * <p>
 * Description: External system mandant data configuration key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.08.2024 13:56
 */
public class BCcExternalSystemMandantDataConfigurationKey {

	private final BCnMandant mandant;
	private final String dataContext;

	/**
	 * @param aMandant mandant data context
	 * @param aDataContext data context
	 */
	public BCcExternalSystemMandantDataConfigurationKey(BCnMandant aMandant, String aDataContext) {
		if (aMandant == null) {
			throw new IllegalArgumentException("Mandant is mandatory");
		}
		mandant = aMandant;
		dataContext = aDataContext;
	}

	/**
	 * @param aMandant mandant
	 */
	public BCcExternalSystemMandantDataConfigurationKey(BCnMandant aMandant) {
		this(aMandant, null);
	}

	@Override
	public boolean equals(Object aOther) {
		if (this == aOther) {
			return true;
		}
		if (aOther == null || getClass() != aOther.getClass()) {
			return false;
		}
		BCcExternalSystemMandantDataConfigurationKey that = (BCcExternalSystemMandantDataConfigurationKey) aOther;
		return mandant == that.mandant && Objects.equals(dataContext, that.dataContext);
	}

	@Override
	public int hashCode() {
		return Objects.hash(mandant, dataContext);
	}
}
