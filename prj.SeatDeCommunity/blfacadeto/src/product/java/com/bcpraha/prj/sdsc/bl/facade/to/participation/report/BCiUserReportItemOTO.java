package com.bcpraha.prj.sdsc.bl.facade.to.participation.report;

import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;

/**
 * <p>
 * Title: {@link BCiUserReportItemOTO}
 * </p>
 * <p>
 * Description: User report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.02.2019 10:45
 */
public interface BCiUserReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the salutation
	 */
	BCnSalutationType getSalutationType();

	/**
	 * @return the identifier of the portal user
	 */
	Integer getPortalUserId();

	/**
	 * @return the first name
	 */
	String getFirstName();

	/**
	 * @return the last name
	 */
	String getLastName();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the salesman number
	 */
	String getSalesmanNumber();

	/**
	 * @return the type of the salesman
	 */
	BCnSalesmanType getSalesmanType();

	/**
	 * @return the salesman status
	 */
	BCnSalesmanStatus getSalesmanStatus();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the dealer's street
	 */
	String getStreet();

	/**
	 * @return the dealer's city
	 */
	String getCity();

	/**
	 * @return the dealer's ZIP
	 */
	String getZip();

	/**
	 * @return the name of the district
	 */
	String getDistrictName();

	/**
	 * @return the name of the region
	 */
	String getRegionName();

	/**
	 * @return Indicates the "A-Dealer" flag
	 */
	Boolean getIsADealer();

	/**
	 * @return the annual sales target
	 */
	Integer getAnnualSalesTarget();

	/**
	 * @return the registration date
	 */
	Date getRegistrationDate();

	/**
	 * @return the last agreement acceptance date
	 */
	Date getLastAgreementAcceptanceDate();

	/**
	 * @return the last login date
	 */
	Date getLastLoginDate();

	/**
	 * @return the map with the competitions and the dates of salesman's participation acceptance
	 */
	Map<BCcDataId, Date> getSalesmanCompetitionParticipationDateMap();

}
