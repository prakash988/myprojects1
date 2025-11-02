package com.bcpraha.prj.hdsm.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnAnfrageGridViewType}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18-05-2023 10:49
 */
@PlEnum(generateConstants = true)
public enum BCnAnfrageGridViewType implements BCiEnumItem, BCiGridViewType {
	/* @formatter:off */
	// default configuration is persistent in a storage
	DEFAULT("Anfrage default configuration", null, null),
	DEALER("Anfrage  dealer configuration", null, null),
	VON_MEINER_ROLLE_ERSTELLT("Von meiner Rolle erstellt (offen) ", null, null),

	ZU_BEARBEITEN_VON("Zu bearbeiten von ", null, null),
	ZU_BEARBEITEN_VON_MEINER_ROLLE("Zu bearbeiten von meiner Rolle", null, null),
	ZU_BEARBEITEN_VON_ROLLE_HAENDLER("Zu bearbeiten von Rolle Händler", null, null),
	LESEBESTAETIGUNG_OFFEN_FUR("Lesebestätigung offen für meine Rolle ", null, null),
	LESEBESTAETIGUNG_OFFEN_FUR_MEINE_ROLLE("Lesebestätigung offen für meine Rolle ", null, null),
	LESEBESTAETIGUNG_OFFEN_FUR_ROLLE_HAENDLER("Lesebestätigung offen für Rolle Händler", null, null),
	VON_MIR_UMZUSETZEN("Von mir umzusetzen", null, null),
	VON_MIR_FREIZUGEBEN("Von mir friezugeben", null, null);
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
	BCnAnfrageGridViewType(final String aText, final BCiGridViewType aRootViewType, final BCiGridViewType aFallbackRootViewType) {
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
