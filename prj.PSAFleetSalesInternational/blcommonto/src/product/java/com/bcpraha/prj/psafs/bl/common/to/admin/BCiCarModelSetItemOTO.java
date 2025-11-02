package com.bcpraha.prj.psafs.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCarModelSetItemOTO}
 * </p>
 * <p>
 * Description: The car model set item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 30.5.2018 10:08:31
 */

@PlTO(idProperty = "carModelSetId")
@BlTO
public interface BCiCarModelSetItemOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the car model set
	 *
	 * @return identifier of the car model set
	 */
	BCcDataId getCarModelSetId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return origin type
	 */
	BCnDataOriginType getOriginType();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the car model set code
	 */
	String getCarModelSetCode();

	/**
	 * @return the car model set name
	 */
	String getCarModelSetName();

	/**
	 * @return the car model set description
	 */
	String getCarModelSetDescription();

	/**
	 * @return car model type
	 */
	BCnCarModelType getCarModelSetType();

	/**
	 * @return the isActive flag
	 */
	boolean isActive();

	/**
	 * @return the used flag
	 */
	boolean isUsed();

	/**
	 * @return is available for dealers flag
	 */
	boolean isAvailableForDealers();

	/**
	 * @return the car model count
	 */
	Integer getCarModelCount();

	/**
	 * @return the createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return the createAt
	 */
	Date getCreatedAt();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();
}
