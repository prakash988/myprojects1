package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelUpdateRuleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelForGridEO}
 * </p>
 * <p>
 * Description: Protocol Mass Modification Car Model For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.05.2024 16:32
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolMassModificationCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_FIELD_NAME, unique = true, insertable = false, updatable = false)
	private BCcDataId protocolMassModificationCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolMassOperationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolBaseConditionCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Type(type = BCcProtocolMassModificationCarModelUpdateRuleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_UPDATE_RULE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule;

	@Type(type = BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.DISCOUNT_BASIS_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FOR_GRID_ENTITY.CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date changeDate;

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassModificationCarModelId();
	}

	/**
	 * @return the protocolMassModificationCarModelId
	 */
	public BCcDataId getProtocolMassModificationCarModelId() {
		return protocolMassModificationCarModelId;
	}

	/**
	 * @return the protocolMassOperationId
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return the protocolBaseConditionCarModelId
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the carModelUpdateRule
	 */
	public BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule() {
		return carModelUpdateRule;
	}

	/**
	 * @return the discountBasisType
	 */
	public BCnProtocolMassModificationCarModelDiscountBasisType getDiscountBasisType() {
		return discountBasisType;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return change date
	 */
	public Date getChangeDate() {
		return changeDate;
	}
}
