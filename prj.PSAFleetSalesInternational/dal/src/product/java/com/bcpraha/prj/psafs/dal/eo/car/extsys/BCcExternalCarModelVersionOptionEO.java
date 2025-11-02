package com.bcpraha.prj.psafs.dal.eo.car.extsys;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelVersionOptionEO}
 * </p>
 * <p>
 * Description: External car model version option EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.01.2022 14:43
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelVersionOptionEO extends BCcCommonPersistentEO
		implements BCiMarketMandantDependentEO, BCiExternalCarModelData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelVersionOptionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcExternalCarModelVersionEO externalCarModelVersion;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcExternalCarModelOptionEO externalCarModelOption;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MINIMAL_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MINIMAL_PRICE_PRECISION, scale = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MINIMAL_PRICE_SCALE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MINIMAL_PRICE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MINIMAL_PRICE_NULLABLE)
	private BigDecimal minimalPrice;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MAXIMAL_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MAXIMAL_PRICE_PRECISION, scale = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MAXIMAL_PRICE_SCALE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MAXIMAL_PRICE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.MAXIMAL_PRICE_NULLABLE)
	private BigDecimal maximalPrice;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.IS_SIGNIFICANT_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.IS_SIGNIFICANT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.IS_SIGNIFICANT_NULLABLE)
	private boolean isSignificant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.INCOMPLETE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.INCOMPLETE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_OPTION_ENTITY.INCOMPLETE_NULLABLE)
	private boolean incomplete;

	/**
	 * Constructs {@link BCcExternalCarModelVersionOptionEO}
	 */
	public BCcExternalCarModelVersionOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelVersionOptionId();
	}

	/**
	 * @return the externalCarModelVersionOptionId
	 */
	public BCcDataId getExternalCarModelVersionOptionId() {
		return externalCarModelVersionOptionId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		if (externalCarModelVersion != null) {
			return externalCarModelVersion.getMarketMandant();
		}
		else if (externalCarModelOption != null) {
			return externalCarModelOption.getMarketMandant();
		}
		else {
			return null;
		}
	}

	/**
	 * @return the externalCarModelVersion
	 */
	public BCcExternalCarModelVersionEO getExternalCarModelVersion() {
		return externalCarModelVersion;
	}

	/**
	 * @param aExternalCarModelVersion the externalCarModelVersion
	 */
	public void setExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersion) {
		externalCarModelVersion = aExternalCarModelVersion;
	}

	/**
	 * @return the externalCarModelOption
	 */
	public BCcExternalCarModelOptionEO getExternalCarModelOption() {
		return externalCarModelOption;
	}

	/**
	 * @param aExternalCarModelOption the externalCarModelOption
	 */
	public void setExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOption) {
		externalCarModelOption = aExternalCarModelOption;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the minimalPrice
	 */
	public BigDecimal getMinimalPrice() {
		return minimalPrice;
	}

	/**
	 * @param aMinimalPrice the minimalPrice
	 */
	public void setMinimalPrice(BigDecimal aMinimalPrice) {
		minimalPrice = aMinimalPrice;
	}

	/**
	 * @return the maximalPrice
	 */
	public BigDecimal getMaximalPrice() {
		return maximalPrice;
	}

	/**
	 * @param aMaximalPrice the maximalPrice
	 */
	public void setMaximalPrice(BigDecimal aMaximalPrice) {
		maximalPrice = aMaximalPrice;
	}

	/**
	 * @return the state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * @param aState the state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * @return the significant
	 */
	public boolean isSignificant() {
		return isSignificant;
	}

	/**
	 * @param aSignificant the significant
	 */
	public void setSignificant(boolean aSignificant) {
		isSignificant = aSignificant;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the importDate
	 */
	public Date getImportDate() {
		return importDate;
	}

	/**
	 * @param aImportDate the importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}

	/**
	 * @return the incomplete
	 */
	public boolean isIncomplete() {
		return incomplete;
	}

	/**
	 * @param aIncomplete the incomplete
	 */
	public void setIncomplete(boolean aIncomplete) {
		incomplete = aIncomplete;
	}
}
