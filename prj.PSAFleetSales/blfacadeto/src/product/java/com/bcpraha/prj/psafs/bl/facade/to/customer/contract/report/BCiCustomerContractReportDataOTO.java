package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractReportDataOTO}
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
 * @version $Rev$
 * @date 7. 4. 2014 9:57:39
 */
public interface BCiCustomerContractReportDataOTO extends BCiOutputDataObject {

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

	/* Dealer data */

	/**
	 * @return indicates whether the dealer represents the mandant (Peugeot or Citroen dealer) or not
	 */
	boolean getIsMandantDealer();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the dealerName
	 */
	String getDealerName();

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
	 * @return the code of the customer contract type
	 */
	String getCustomerContractTypeCode();

	/**
	 * @return the customer contract type alias
	 */
	String getCustomerContractTypeAlias();

	/**
	 * @return the code of the customer contract name
	 */
	String getCustomerContractTypeName();

	/**
	 * @return Indicates whether the certificate for employee exists
	 */
	boolean getIsCertificateEmployee();

	/**
	 * @return Indicates whether the action bonus is supported
	 */
	boolean getIsActionBonusSupported();

	/**
	 * @return Indicates whether the action code is supported
	 */
	boolean getIsActionCodeSupported();

	/**
	 * @return the list of special bonuses
	 */
	@Nullable(false)
	List<BCiCustomerContractSpecialBonusOTO> getSpecialBonusList();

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

	/* Misc */

	/**
	 * @return the current user display name
	 */
	String getCurrentUserDisplayName();

	/**
	 * @return current date
	 */
	Date getCurrentDate();

}
