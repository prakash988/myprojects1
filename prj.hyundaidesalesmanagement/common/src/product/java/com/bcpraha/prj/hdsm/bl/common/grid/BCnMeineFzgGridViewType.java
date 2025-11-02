package com.bcpraha.prj.hdsm.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnMeineFzgGridViewType}
 * </p>
 * <p>
 * Description:  Available program codes of the Meine Fahrzeuge grid configurations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 05.12.2019 14:29:47
 */
@PlEnum(generateConstants = true)
public enum BCnMeineFzgGridViewType implements BCiEnumItem, BCiGridViewType {

	/* @formatter:off */

	// default configuration is persistent in a storage
	DEFAULT("Meine Fahrzeuge default configuration", null, null),

	// Meine Fahrzeuge portlet
	MEINE_OFFENEN_BESTELLUNGEN("MEINE_OFFENEN_BESTELLUNGEN", null, null),
	MEINE_LAGERBESTAND("MEINE_LAGERBESTAND", null, null),
	MEINE_LAGERBESTAND_LESS("MEINE_LAGERBESTAND_LESS", null, null),
	MEINE_LAGERBESTAND_IN_BETWEEN("MEINE_LAGERBESTAND_IN_BETWEEN", null, null),
	MEINE_LAGERBESTAND_GREATER("MEINE_LAGERBESTAND_GREATER", null, null),
	MEINE_VFW("MEINE_VFW", null, null),
	MEINE_VFW_LESS("MEINE_VFW_LESS", null, null),
	MEINE_VFW_IN_BETWEEN("MEINE_VFW_IN_BETWEEN", null, null),
	MEINE_VFW_GREATER("MEINE_VFW_GREATER", null, null),
	BESTAND_GESAMT("BESTAND_GESAMT", null, null),
	MEINE_RETAILS("MEINE_RETAILS", null, null),

	// Car link - bestellnummer link
		CAR_LINK_BESTELLNUMMER("CAR_LINK_BESTELLNUMMER", null, null);

	/* @formatter:on */

	private final String text;
	private final BCiGridViewType persistedRootViewType;
	private final BCiGridViewType persistedDeltaViewType;
	private final BCiGridViewType persistedFallbackRootViewType;

	/**
	 * @param aText the view type description
	 * @param aRootViewType when this value is <code>not null</code>, it is expected, that this
	 *        constant represents a delta configuration. When this value is set to <code>null</code>,
	 *        it is expected, that this constant represents a persisted root configuration.
	 * @param aFallbackRootViewType set this view type when you want to fall back to an alternative
	 *        view, when this one is not persisted in a storage. The configuration loader service is
	 *        responsible for reading this property.
	 */
	BCnMeineFzgGridViewType(final String aText, final BCiGridViewType aRootViewType, final BCiGridViewType aFallbackRootViewType) {
		this.text = aText;
		this.persistedRootViewType = aRootViewType == null ? this : aRootViewType;
		this.persistedDeltaViewType = aRootViewType == null ? null : this;
		this.persistedFallbackRootViewType = aFallbackRootViewType;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiGridViewType getRootViewType() {
		return this.persistedRootViewType;
	}

	@Override
	public BCiGridViewType getFallbackRootViewType() {
		return this.persistedFallbackRootViewType;
	}

	@Override
	public BCiGridViewType getDeltaViewType() {
		return this.persistedDeltaViewType;
	}

	@Override
	public String getProgramCode() {
		return this.name();
	}

	@Override
	public boolean isDelta() {
		return this.persistedDeltaViewType != null;
	}

	@Override
	public String getName() {
		return name();
	}

}
