package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryItemOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 496 $
 * @date 2.5.2014 14:38:37
 */
@BlTO
@PlTO (idProperty = "customerRelationId")
public interface BCiCustomerSubsidiaryItemOTO extends BCiOutputDataObject {

	/**
	 * @return customer relation id
	 */
	BCcDataId getCustomerRelationId();

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the legal name of customer
	 */
	String getCustomerLegalName();

	/**
	 * @return the list of active RRDI numbers
	 */
	String getCustomerRrdiNumbers();

	/**
	 * @return the leaser flag
	 */
	boolean isLeaser();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return state
	 */
	BCnDataLifecycleState getState();

}
