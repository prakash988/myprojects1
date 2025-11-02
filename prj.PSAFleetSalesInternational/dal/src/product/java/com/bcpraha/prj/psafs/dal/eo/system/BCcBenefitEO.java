package com.bcpraha.prj.psafs.dal.eo.system;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBenefitEO}
 * </p>
 * <p>
 * Description: Benefit EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.05.2021 15:36
 */
@Entity
@Table(name = BCcgMetadata.DSY_BENEFIT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_BENEFIT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_BENEFIT_ENTITY.SEQUENCE_NAME)
})
public class BCcBenefitEO extends BCcCommonPersistentEO implements BCiMarketDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_BENEFIT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_NULLABLE, unique = true)
	private BCcDataId benefitId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_BENEFIT_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_BENEFIT_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_NULLABLE, length = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_CODE_LENGTH)
	private String benefitCode;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_NULLABLE, length = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_NAME_LENGTH)
	private String benefitName;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.DEFAULT_DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DSY_BENEFIT_ENTITY.DEFAULT_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.DEFAULT_DESCRIPTION_NULLABLE)
	private String defaultDescription;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_BENEFIT_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcBenefitEO}
	 */
	public BCcBenefitEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return null;
	}

	/**
	 * @return the benefit
	 */
	public BCcDataId getBenefitId() {
		return benefitId;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	@Override
	public BCcDataId getItemId() {
		return getBenefitId();
	}

	@Override
	public String getItemCode() {
		return getBenefitCode();
	}

	@Override
	public String getItemName() {
		return getBenefitName();
	}

	/**
	 * @return the benefitCode
	 */
	public String getBenefitCode() {
		return benefitCode;
	}

	/**
	 * @param aBenefitCode the benefitCode
	 */
	public void setBenefitCode(String aBenefitCode) {
		benefitCode = aBenefitCode;
	}

	/**
	 * @return the benefitName
	 */
	public String getBenefitName() {
		return benefitName;
	}

	/**
	 * @param aBenefitName the benefitName
	 */
	public void setBenefitName(String aBenefitName) {
		benefitName = aBenefitName;
	}

	/**
	 * @return the defaultDescription
	 */
	public String getDefaultDescription() {
		return defaultDescription;
	}

	/**
	 * @param aDefaultDescription the defaultDescription
	 */
	public void setDefaultDescription(String aDefaultDescription) {
		defaultDescription = aDefaultDescription;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
