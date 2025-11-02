package com.bcpraha.prj.psafs.dal.eo.finance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalCarSegmentEO}
 * </p>
 * <p>
 * Description: teh financial approval car segment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 07.06.2022 16:19
 */
@Entity
@Table(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalCarSegmentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalCarSegmentId;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_NULLABLE, length = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_LENGTH, insertable = false, updatable = false)
	private String carSegmentCode;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_NULLABLE, length = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_LENGTH, insertable = false, updatable = false)
	private String carSegmentName;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	@Type(type = BCcCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	private BCnCarUtilizationType carUtilizationType;

	@Nullable(BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LFA_FINANCIAL_APPROVAL_CAR_SEGMENT_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	/**
	 * Constructs {@link BCcFinancialApprovalCarSegmentEO}
	 */
	public BCcFinancialApprovalCarSegmentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalCarSegmentId();
	}

	/**
	 * @return the financial approval car segment identifier
	 */
	public BCcDataId getFinancialApprovalCarSegmentId() {
		return financialApprovalCarSegmentId;
	}

	/**
	 * @return the car segment code
	 */
	public String getCarSegmentCode() {
		return carSegmentCode;
	}

	/**
	 * @param aCarSegmentCode the car segment code
	 */
	public void setCarSegmentCode(String aCarSegmentCode) {
		carSegmentCode = aCarSegmentCode;
	}

	/**
	 * @return the car segment name
	 */
	public String getCarSegmentName() {
		return carSegmentName;
	}

	/**
	 * @param aCarSegmentName the car segment name
	 */
	public void setCarSegmentName(String aCarSegmentName) {
		carSegmentName = aCarSegmentName;
	}

	/**
	 * @return the carUtilizationType
	 */
	public BCnCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * @param aCarUtilizationType the carUtilizationType
	 */
	public void setCarUtilizationType(BCnCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}
}
