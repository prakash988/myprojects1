package com.bcpraha.prj.sdsc.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationEO}
 * </p>
 * <p>
 * Description: System configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 3:00 PM
 */
@Entity
@Table(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.ENTITY_NAME)
public class BCcSystemConfigurationEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId systemConfigurationId;

	@Nullable(BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEXT_USER_ACCOUNT_GROUP_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEXT_USER_ACCOUNT_GROUP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEXT_USER_ACCOUNT_GROUP_NUMBER_NULLABLE)
	private Integer nextUserAccountGroupNumber;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AGE_OF_OFFER_SALES_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_AGE_OF_OFFER_SALES_IN_DAYS_NULLABLE)
	private Integer maximalAgeOfOfferedSalesInDays;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.OFFER_SALES_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.OFFER_SALES_SINCE_NULLABLE)
	private Date offerSalesSince;

	/**
	 * Constructs {@link BCcSystemConfigurationEO}
	 */
	public BCcSystemConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSystemConfigurationId();
	}

	/**
	 * @return the systemConfigurationId
	 */
	public BCcDataId getSystemConfigurationId() {
		return systemConfigurationId;
	}

	/**
	 * @return the nextUserAccountGroupNumber
	 */
	public Integer getNextUserAccountGroupNumber() {
		return nextUserAccountGroupNumber;
	}

	/**
	 * @param aNextUserAccountGroupNumber the nextUserAccountGroupNumber
	 */
	public void setNextUserAccountGroupNumber(Integer aNextUserAccountGroupNumber) {
		nextUserAccountGroupNumber = aNextUserAccountGroupNumber;
	}

	/**
	 * @return maximal age of offered sales in days
	 */
	public Integer getMaximalAgeOfOfferedSalesInDays() {
		return maximalAgeOfOfferedSalesInDays;
	}

	/**
	 * @param aMaximalAgeOfOfferedSalesInDays maximal age of offered sales in days
	 */
	public void setMaximalAgeOfOfferedSalesInDays(Integer aMaximalAgeOfOfferedSalesInDays) {
		maximalAgeOfOfferedSalesInDays = aMaximalAgeOfOfferedSalesInDays;
	}

	/**
	 * @return offer sales since
	 */
	public Date getOfferSalesSince() {
		return offerSalesSince;
	}

	/**
	 * @param aOfferSalesSince offer sales since
	 */
	public void setOfferSalesSince(Date aOfferSalesSince) {
		offerSalesSince = aOfferSalesSince;
	}
}
