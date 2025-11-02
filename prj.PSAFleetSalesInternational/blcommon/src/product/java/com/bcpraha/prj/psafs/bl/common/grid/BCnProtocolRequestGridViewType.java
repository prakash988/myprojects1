package com.bcpraha.prj.psafs.bl.common.grid;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.grid.BCiGridViewType;

/**
 * <p>
 * Title: {@link BCnProtocolRequestGridViewType}
 * </p>
 * <p>
 * Description: protocol request grid view type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/18/2020 1:48 PM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestGridViewType implements BCiEnumItem, BCiGridViewType {

	// default configuration is persistent in a storage
	DEFAULT("Protocol request default configuration", null, null),
	PROTOCOL_REQUEST_OVERVIEW("Protocol request overview configuration", DEFAULT, null),
	ONE_DAY_OLD_REQUESTS("One days old requests", PROTOCOL_REQUEST_OVERVIEW, null),
	TWO_DAYS_OLD_REQUESTS("Two days old requests", PROTOCOL_REQUEST_OVERVIEW, null),
	THREE_DAYS_OLD_REQUESTS("Three days old requests", PROTOCOL_REQUEST_OVERVIEW, null),
	MORE_DAYS_OLD_REQUESTS("More days old requests", PROTOCOL_REQUEST_OVERVIEW, null),
	PROTOCOL_HISTORY("Protocol history configuration", DEFAULT, null);

	private final String text;
	private final BCiGridViewType persistedRootViewType;
	private final BCiGridViewType persistedDeltaViewType;
	private final BCiGridViewType persistedFallbackRootViewType;

	/**
	 * @param aText the view type description
	 * @param aRootViewType when this value is <code>not null</code>, it is expected, that this
	 * 		constant represents a delta configuration. When this value is set to <code>null</code>,
	 * 		it is expected, that this constant represents a persisted root configuration.
	 * @param aFallbackRootViewType set this view type when you want to fall back to an alternative
	 * 		view, when this one is not persisted in a storage. The configuration loader service is
	 * 		responsible for reading this property.
	 */
	BCnProtocolRequestGridViewType(final String aText, final BCiGridViewType aRootViewType, final BCiGridViewType aFallbackRootViewType) {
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
