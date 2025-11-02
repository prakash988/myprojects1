package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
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
 * @date 13.2.2013 14:24:04
 * @version $Rev$
 */
@PlTO(idProperty = "customerId")
@BlTO
public interface BCiCustomerItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the businessCustomerNumber
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the national ident of customer
	 */
	String getCustomerNationalIdent();

	/**
	 * @return the dealerName
	 */
	String getCustomerName();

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
	 * @return the broker ident of customer
	 */
	String getCustomerBrokerIdent();

	/**
	 * @return the identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return <code>true</code> if the dealer is local or not
	 */
	Boolean getIsLocalDealer();

	/**
	 * @return the responsibleDealerPersonName
	 */
	String getResponsibleDealerPersonName();

	/**
	 * @return the responsibleSalesAreaUserName (KAM)
	 */
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return the responsibleSalesAreaUserName (B2B)
	 */
	String getResponsibleSalesAreaB2bUserName();

	/**
	 * @return the KAM sales are name
	 */
	String getKamSalesAreaName();
	
	/**
	 * @return the sales are name
	 */
	String getSalesAreaName();

	/**
	 * @return the customerType
	 */
	BCnCustomerType getCustomerType();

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
	 * @return vehicle annual demand
	 */
	Integer getVehicleAnnualDemand();

	/**
	 * @return vehicle annual demand for mandant
	 */
	Integer getVehicleAnnualDemandForMandant();

	/**
	 * @return vehicle count
	 */
	Integer getVehicleCount();

	/**
	 * @return the name of the contract type
	 */
	String getContractTypeName();

	/**
	 * @return the contract state
	 */
	BCnCustomerContractState getContractState();

	/**
	 * @return the end date of the contract
	 */
	Date getContractValidUntil();

}
