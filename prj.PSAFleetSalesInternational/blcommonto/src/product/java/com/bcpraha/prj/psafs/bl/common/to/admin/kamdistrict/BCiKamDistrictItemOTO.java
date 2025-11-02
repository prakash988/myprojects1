package com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiKamDistrictItemOTO}
 * </p>
 * <p>
 * Description: KAM district item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 16:34
 */
@PlTO(idProperty = "kamDistrictId")
@BlTO
public interface BCiKamDistrictItemOTO extends BCiOutputDataObject {

	/**
	 * Gets kam district id.
	 *
	 * @return the kam district id
	 */
	BCcDataId getKamDistrictId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets kam district name.
	 *
	 * @return kam district name
	 */
	String getKamDistrictName();

	/**
	 * Gets responsible user name.
	 *
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * Gets included zip rules.
	 *
	 * @return included zip rules
	 */
	String getIncludedZipRules();

	/**
	 * Gets excluded zip rules.
	 *
	 * @return excluded zip rules
	 */
	String getExcludedZipRules();

}
