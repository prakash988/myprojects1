package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;

/**
 * <p>
 * Title: {@link BCiCustomerItemOTO}
 * </p>
 * <p>
 * Description: Customer item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 14:24:04
 */
@PlTO(idProperty = "customerId")
@BlTO
public interface BCiCustomerItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the marketName
	 */
	String getMarketName();

	/**
	 * @return the customer code
	 */
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the customer Vat ident
	 */
	String getCustomerVatIdent();

	/**
	 * @return the customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return duns number
	 */
	String getDunsNumber();

	/**
	 * @return the list of active RRDI numbers
	 */
	String getCustomerRrdiNumbers();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the customer care type
	 */
	BCnCustomerCareType getCustomerCareType();

	/**
	 * @return the responsibleKamUserName (KAM)
	 */
	String getResponsibleKamUserName();

	/**
	 * @return the responsibleZoneManagerUserName (B2B)
	 */
	String getResponsibleZoneManagerUserName();

	/**
	 * @return the KAM district name
	 */
	String getKamDistrictName();

	/**
	 * @return the sales are name
	 */
	String getSalesAreaName();

	/**
	 * @return the customerType
	 */
	BCnCustomerType getCustomerType();

	/**
	 * @return is leaser
	 */
	Boolean getIsLeaser();

	/**
	 * @return customer business type name
	 */
	String getCustomerBusinessTypeName();

	/**
	 * @return the isDirectCustomerCare
	 */
	Boolean getIsDirectCustomerCare();

	/**
	 * @return the customer classification name
	 */
	String getCustomerClassificationName();

	/**
	 * @return the customerRelationType
	 */
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * @return the master customer ID
	 */
	BCcDataId getMasterCustomerId();

	/**
	 * @return the master customer legal name
	 */
	String getMasterCustomerLegalName();

	/**
	 * @return the list of active RRDI numbers of the master customer
	 */
	String getMasterCustomerRrdiNumbers();

	/**
	 * @return payment term lead type name
	 */
	String getPaymentTermLeadTypeName();

	/**
	 * @return payment term lead time in days
	 */
	Integer getPaymentTermLeadTimeInDays();

	/**
	 * @return total annual demand
	 */
	Integer getTotalAnnualDemand();

	/**
	 * @return peugeot annual demand
	 */
	Integer getPeugeotAnnualDemand();

	/**
	 * @return citroen annual demand
	 */
	Integer getCitroenAnnualDemand();

	/**
	 * @return ds annual demand
	 */
	Integer getDsAnnualDemand();

	/**
	 * @return opel annual demand
	 */
	Integer getOpelAnnualDemand();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return peugeot remaining protocol days
	 */
	Integer getPeugeotProtocolRemainingDays();

	/**
	 * @return citroen remaining protocol days
	 */
	Integer getCitroenProtocolRemainingDays();

	/**
	 * @return ds remaining protocol days
	 */
	Integer getDsProtocolRemainingDays();

	/**
	 * @return opel remaining protocol days
	 */
	Integer getOpelProtocolRemainingDays();

	/**
	 * @return vauxhall remaining protocol days
	 */
	Integer getVauxhallProtocolRemainingDays();

	/**
	 * @return created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

}
