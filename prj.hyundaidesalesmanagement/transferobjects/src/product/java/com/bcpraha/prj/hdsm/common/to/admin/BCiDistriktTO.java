package com.bcpraha.prj.hdsm.common.to.admin;

/**
 * <p>
 * Title: {@link BCiDistriktTO}
 * </p>
 * <p>
 * Description: District TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/24/2019 9:21 AM
 */
public interface BCiDistriktTO {

	/**
	 * Gets district Id
	 *
	 * @return regionId
	 */
	Long getIdDistrikt();

	/**
	 * Gets region Id
	 *
	 * @return regionId
	 */
	Long getRegionId();

	/**
	 * Gets district code
	 *
	 * @return district code
	 */
	String getCode();

}
