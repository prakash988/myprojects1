package com.bcpraha.prj.psafs.bl.facade.to.admin.system;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationITO}
 * </p>
 * <p>
 * Description: market system configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 15:43
 */
@PlTO
public interface BCiMarketSystemConfigurationITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * Gets preferred language id.
	 *
	 * @return the preferred language id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.PREFERRED_LANGUAGE_ID_NULLABLE)
	BCcDataId getPreferredLanguageId();

	/**
	 * Gets distance unit type.
	 *
	 * @return the distance unit type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.DISTANCE_UNIT_TYPE_NULLABLE)
	BCnDistanceUnitType getDistanceUnitType();

	/**
	 * @return is protocol accounting definition ds mandant code independent on citroen
	 */
	boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen();

	/**
	 * Gets customer national ident name.
	 *
	 * @return the customer national ident name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_NATIONAL_IDENT_NAME_LENGTH)
	String getCustomerNationalIdentName();

	/**
	 * Gets protocol remaining days threshold.
	 *
	 * @return the protocol remaining days threshold
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.PROTOCOL_REMAINING_DAYS_THRESHOLD_NULLABLE)
	Integer getProtocolRemainingDaysThreshold();

	/**
	 * Gets customer without protocol in days.
	 *
	 * @return customer without protocol in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.CUSTOMER_WITHOUT_PROTOCOL_IN_DAYS_NULLABLE)
	Integer getCustomerWithoutProtocolInDays();

	/**
	 * @return short Term solicitation analysis in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.SHORT_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	@Min(1)
	Integer getShortTermSolicitationAnalysisInDays();

	/**
	 * @return long term solicitation analysis in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.LONG_TERM_SOLICITATION_ANALYSIS_IN_DAYS_NULLABLE)
	@Min(1)
	Integer getLongTermSolicitationAnalysisInDays();

	/**
	 * @return scoring points validity in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.SCORING_POINTS_VALIDITY_IN_DAYS_NULLABLE)
	@Min(1)
	Integer getScoringPointsValidityInDays();

	/**
	 * @return is scoring tool protocol solicitation document mandatory
	 */
	boolean isScoringToolProtocolSolicitationDocumentMandatory();

	/**
	 * Gets is protocol management supported.
	 *
	 * @return is protocol management supported
	 */
	boolean isProtocolManagementSupported();

	/**
	 * @return is multi mandant protocol creation supported
	 */
	boolean isMultiMandantProtocolCreationSupported();

	/**
	 * @return is default discount generated in protocol solicitation
	 */
	boolean isDefaultDiscountGeneratedInProtocolSolicitation();

	/**
	 * Gets is financial approval supported.
	 *
	 * @return is financial approval supported
	 */
	boolean isFinancialApprovalSupported();

	/**
	 * Gets is alphanumeric zip code supported.
	 *
	 * @return is alphanumeric zip code supported
	 */
	boolean isAlphanumericZipCodeSupported();

	/**
	 * Gets is Dvla supported.
	 *
	 * @return is Dvla supported
	 */
	boolean isDvlaSupported();

	/**
	 * Gets is cap reference supported.
	 *
	 * @return is cap reference supported
	 */
	boolean isCapReferenceSupported();

	/**
	 * Gets is login enabled.
	 *
	 * @return is login enabled
	 */
	boolean isLoginEnabled();

}
