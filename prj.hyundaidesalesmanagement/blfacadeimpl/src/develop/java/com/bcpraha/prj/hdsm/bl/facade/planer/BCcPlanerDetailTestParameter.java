package com.bcpraha.prj.hdsm.bl.facade.planer;

/**
 * <p>
 * Title: {@link BCcPlanerDetailTestParameter}
 * </p>
 * <p>
 * Description: Test parameter for Planer detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/14/2019 8:31 AM
 */
public class BCcPlanerDetailTestParameter implements BCiPlanerDetailTestParameter {

	/**
	 * Jahre
	 */
	private final int jahre;

	/**
	 * Haendler ID
	 */
	private final long haendlerId;

	/**
	 * LW-Planer detail test parameter
	 * @param aJahre jahr
	 * @param aHaendlerId id haendler
	 */
	public BCcPlanerDetailTestParameter(int aJahre, long aHaendlerId) {
		jahre = aJahre;
		haendlerId = aHaendlerId;
	}

	@Override
	public Integer getRequestJahre() {
		return jahre;
	}

	@Override
	public Long getRequestHaendlerId() {
		return haendlerId;
	}
}
