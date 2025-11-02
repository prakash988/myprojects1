package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractAppendix1ReportDataOTO}
 * </p>
 * <p>
 * Description: Customer contract report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 7. 4. 2014 9:57:39
 * @version $Rev$
 */
public interface BCiCustomerContractAppendix1ReportDataOTO extends BCiOutputDataObject {

	/* Customer data */
	/**
	 * @return the number of the business customer
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the name of customer
	 */
	String getCustomerName();

	/**
	 * @return the street
	 */
	String getCustomerStreet();

	/**
	 * @return the streetNumber
	 */
	String getCustomerStreetNumber();

	/**
	 * @return the city
	 */
	String getCustomerCity();

	/**
	 * @return the zip
	 */
	String getCustomerZip();

	/**
	 * @return the name of the main customer person
	 */
	String getMainCustomerPersonName();

	/**
	 * @return the job name of the main customer person
	 */
	String getMainCustomerPersonJobName();

	/**
	 * @return the phone number of the main customer person
	 */
	String getMainCustomerPersonPhone();

	/* Dealer data */

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the dealerName
	 */
	String getDealerName();

	/**
	 * @return the name of the sales area
	 */
	String getSalesAreaName();

	/**
	 * @return the street
	 */
	String getDealerStreet();

	/**
	 * @return the streetNumber
	 */
	String getDealerStreetNumber();

	/**
	 * @return the city
	 */
	String getDealerCity();

	/**
	 * @return the zip
	 */
	String getDealerZip();

	/**
	 * @return the name of the main dealer person
	 */
	String getMainDealerPersonName();

	/**
	 * @return the job name of the main dealer person
	 */
	String getMainDealerPersonJobName();

	/**
	 * @return the phone number of the main dealer person
	 */
	String getMainDealerPersonPhone();

	/* Customer profile data */

	/**
	 * @return the information about the branch
	 */
	String getCustomerBranchName();

	/**
	 * @return the number of employees
	 */
	Integer getEmployeeCount();

	/**
	 * @return the private vehicle lifetime
	 */
	Integer getPrivateVehicleLifetime();

	/**
	 * @return the annual private vehicle mileage
	 */
	Integer getAnnualPrivateVehicleMileage();

	/**
	 * @return the commercial vehicle lifetime
	 */
	Integer getCommercialVehicleLifetime();

	/**
	 * @return the annual commercial vehicle mileage
	 */
	Integer getAnnualCommercialVehicleMileage();

	/**
	 * @return the type of the financing
	 */
	String getFinancingTypeName();

	/**
	 * @return the name of the financing provider
	 */
	String getFinancingProviderName();

	/**
	 * @return the list of vehicle segments
	 */
	List<BCiVehicleSegmentItemOTO> getVehicleSegmentList();

	/**
	 * @return total (exact) number of vehicles
	 */
	Integer getTotalVehicleCount();

	/**
	 * @return total (exact) number of mandant vehicles
	 */
	Integer getMandantVehicleCount();

	/* Customer contract data */

	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the start date of the contract
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the list of car models with bonuses
	 */
	@Nullable(false)
	List<BCiCustomerContractCarModelBonusReportDataOTO> getCarModelBonusList();
	
	/**
	 * @return the list with car model comments
	 */
	@Nullable(false)
	List<String> getCarModelCommentList();

}
