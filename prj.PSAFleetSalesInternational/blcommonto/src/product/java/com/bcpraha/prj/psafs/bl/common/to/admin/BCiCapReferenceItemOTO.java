package com.bcpraha.prj.psafs.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCapReferenceItemOTO}
 * </p>
 * <p>
 * Description: CAP reference item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2022 12:45
 */
@PlTO(idProperty = "externalCarModelVersionId")
@BlTO
public interface BCiCapReferenceItemOTO extends BCiOutputDataObject {

	/**
	 * Gets car model version id.
	 *
	 * @return car model version
	 */
	BCcDataId getExternalCarModelVersionId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets mandant.
	 *
	 * @return mandant mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets lcdv code.
	 *
	 * @return the LCDV code
	 */
	String getCarModelVersionCode();

	/**
	 * Gets state.
	 *
	 * @return state
	 */
	BCnCarModelAttributeState getState();

	/* Cap reference */

	/**
	 * Gets cap ident.
	 *
	 * @return the cap ident
	 */
	String getCapIdent();

	/**
	 * Gets cap code.
	 *
	 * @return the cap code
	 */
	String getCapCode();

	/**
	 * Gets cap reference effective date.
	 *
	 * @return the cap reference effective date
	 */
	Date getCapReferenceEffectiveDate();

	/**
	 * Gets cap model description.
	 *
	 * @return the cap model description
	 */
	String getCapModelDescription();

	/**
	 * Gets derivative description.
	 *
	 * @return the derivative description
	 */
	String getDerivativeDescription();

	/**
	 * Gets latest car model year.
	 *
	 * @return the latest car model year
	 */
	String getLatestCarModelYear();

}
