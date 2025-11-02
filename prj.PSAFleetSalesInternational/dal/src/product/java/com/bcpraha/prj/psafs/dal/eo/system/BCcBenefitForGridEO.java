package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBenefitForGridEO}
 * </p>
 * <p>
 * Description: KAM district for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/12/2020 12:46
 */
@Entity
@Table(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcBenefitForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_BENEFIT_ENTITY.BENEFIT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.BENEFIT_ID_FIELD_NAME, unique = true)
	private BCcDataId benefitId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.BENEFIT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String benefitCode;

	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.BENEFIT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String benefitName;

	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.DEFAULT_DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String defaultDescription;

	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BENEFIT_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcBenefitForGridEO}
	 */
	public BCcBenefitForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBenefitId();
	}

	/**
	 * @return the benefitId
	 */
	public BCcDataId getBenefitId() {
		return benefitId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the benefit code
	 */
	public String getBenefitCode() {
		return benefitCode;
	}

	/**
	 * @return the benefitName
	 */
	public String getBenefitName() {
		return benefitName;
	}

	/**
	 * @return the defaultDescription
	 */
	public String getDefaultDescription() {
		return defaultDescription;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
