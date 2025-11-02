package com.bcpraha.prj.hdsm.bl.facade.planer;

/**
 * <p>
 * Title: {@link BCiPlanerDetailTestParameter}
 * </p>
 * <p>
 * Description: Interface for test parameter for Planer detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/14/2019 8:27 AM
 */
public interface BCiPlanerDetailTestParameter {

	/**
	 * Gets haendler id for request
	 *
	 * @return haendler id
	 */
	Long getRequestHaendlerId();

	/**
	 * Gets jahre for request detail
	 *
	 * @return jahre
	 */
	Integer getRequestJahre();

}
