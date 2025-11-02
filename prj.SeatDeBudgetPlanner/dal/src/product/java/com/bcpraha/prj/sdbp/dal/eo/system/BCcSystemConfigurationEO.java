package com.bcpraha.prj.sdbp.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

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
 * @author Roman Kunovsky
 * @version $Rev : 705 $
 * @date 11.4.2018 15:47:58
 */
@Entity
@Table(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemConfigurationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId systemConfigurationId;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.MANDANT_NULLABLE)
	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.MANDANT_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.MANDANT_NULLABLE)
	private BCnMandant mandant;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_PROMOTE_ACTION_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_PROMOTE_ACTION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_PROMOTE_ACTION_NUMBER_NULLABLE)
	private Integer nextPromoteActionNumber;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_TOC_TEXT_BLOCK_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_TOC_TEXT_BLOCK_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_TOC_TEXT_BLOCK_NUMBER_NULLABLE)
	private Integer nextTocTextBlockNumber;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_TRANSPORT_PP_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_TRANSPORT_PP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_TRANSPORT_PP_NUMBER_NULLABLE)
	private Integer nextTransportPlanningParameterNumber;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_STOCK_PP_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_STOCK_PP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_STOCK_PP_NUMBER_NULLABLE)
	private Integer nextStockPlanningParameterNumber;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_CORRECTION_PP_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_CORRECTION_PP_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_CORRECTION_PP_NUMBER_NULLABLE)
	private Integer nextCorrectionPlanningParameterNumber;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_CC_CHANNEL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_CC_CHANNEL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.NEXT_CC_CHANNEL_NUMBER_NULLABLE)
	private Integer nextCustomerCategoryChannelNumber;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.IS_FORECAST_V_PLAN_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.IS_FORECAST_V_PLAN_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.IS_FORECAST_V_PLAN_SUPPORTED_NULLABLE)
	private boolean isVolumeForecastPlanningSupported;

	@Nullable(BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.IS_POTENTIAL_V_PLAN_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.IS_POTENTIAL_V_PLAN_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.DSY_SYS_CONFIGURATION_ENTITY.IS_POTENTIAL_V_PLAN_SUPPORTED_NULLABLE)
	private boolean isPotentialVolumePlanningSupported;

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
	 * Gets system configuration id.
	 *
	 * @return the systemConfigurationId
	 */
	public BCcDataId getSystemConfigurationId() {
		return systemConfigurationId;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets next promote action number.
	 *
	 * @return the next car number
	 */
	public Integer getNextPromoteActionNumber() {
		return nextPromoteActionNumber;
	}

	/**
	 * Sets next promote action number.
	 *
	 * @param aNextPromoteActionNumber the next car number
	 */
	public void setNextPromoteActionNumber(Integer aNextPromoteActionNumber) {
		nextPromoteActionNumber = aNextPromoteActionNumber;
	}

	/**
	 * @return the nextTocTextBlockNumber
	 */
	public Integer getNextTocTextBlockNumber() {
		return nextTocTextBlockNumber;
	}

	/**
	 * @param aNextTocTextBlockNumber the nextTocTextBlockNumber
	 */
	public void setNextTocTextBlockNumber(Integer aNextTocTextBlockNumber) {
		nextTocTextBlockNumber = aNextTocTextBlockNumber;
	}

	/**
	 * Gets next transport planning parameter number.
	 *
	 * @return the next transport planning parameter number
	 */
	public Integer getNextTransportPlanningParameterNumber() {
		return nextTransportPlanningParameterNumber;
	}

	/**
	 * Sets next transport planning parameter number.
	 *
	 * @param aNextTransportPlanningParameterNumber the next transport planning parameter number
	 */
	public void setNextTransportPlanningParameterNumber(Integer aNextTransportPlanningParameterNumber) {
		nextTransportPlanningParameterNumber = aNextTransportPlanningParameterNumber;
	}

	/**
	 * Gets next stock planning parameter number.
	 *
	 * @return the next stock planning parameter number
	 */
	public Integer getNextStockPlanningParameterNumber() {
		return nextStockPlanningParameterNumber;
	}

	/**
	 * Sets next stock planning parameter number.
	 *
	 * @param aNextStockPlanningParameterNumber the next stock planning parameter number
	 */
	public void setNextStockPlanningParameterNumber(Integer aNextStockPlanningParameterNumber) {
		nextStockPlanningParameterNumber = aNextStockPlanningParameterNumber;
	}

	/**
	 * Gets next correction planning parameter number.
	 *
	 * @return the next correction planning parameter number
	 */
	public Integer getNextCorrectionPlanningParameterNumber() {
		return nextCorrectionPlanningParameterNumber;
	}

	/**
	 * Sets next correction planning parameter number.
	 *
	 * @param aNextCorrectionPlanningParameterNumber the next correction planning parameter number
	 */
	public void setNextCorrectionPlanningParameterNumber(Integer aNextCorrectionPlanningParameterNumber) {
		nextCorrectionPlanningParameterNumber = aNextCorrectionPlanningParameterNumber;
	}

	/**
	 * @return the nextCustomerCategoryChannelNumber
	 */
	public Integer getNextCustomerCategoryChannelNumber() {
		return nextCustomerCategoryChannelNumber;
	}

	/**
	 * @param aNextCustomerCategoryChannelNumber the nextCustomerCategoryChannelNumber
	 */
	public void setNextCustomerCategoryChannelNumber(Integer aNextCustomerCategoryChannelNumber) {
		nextCustomerCategoryChannelNumber = aNextCustomerCategoryChannelNumber;
	}

	/**
	 * @return the volumeForecastPlanningSupported
	 */
	public boolean isVolumeForecastPlanningSupported() {
		return isVolumeForecastPlanningSupported;
	}

	/**
	 * @param aVolumeForecastPlanningSupported the volumeForecastPlanningSupported
	 */
	public void setVolumeForecastPlanningSupported(boolean aVolumeForecastPlanningSupported) {
		isVolumeForecastPlanningSupported = aVolumeForecastPlanningSupported;
	}

	/**
	 * @return the potentialVolumePlanningSupported
	 */
	public boolean isPotentialVolumePlanningSupported() {
		return isPotentialVolumePlanningSupported;
	}

	/**
	 * @param aPotentialVolumePlanningSupported the potentialVolumePlanningSupported
	 */
	public void setPotentialVolumePlanningSupported(boolean aPotentialVolumePlanningSupported) {
		isPotentialVolumePlanningSupported = aPotentialVolumePlanningSupported;
	}
}
