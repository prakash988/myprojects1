package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionOptionEO}
 * </p>
 * <p>
 * Description: protocol base condition option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.09.2022 10:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionOptionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionOptionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcExternalCarModelOptionEO externalCarModelOption;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal discountAmount;

	/**
	 * Constructs {@link BCcProtocolBaseConditionOptionEO}
	 */
	public BCcProtocolBaseConditionOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionOptionId();
	}

	/**
	 * @return the protocolBaseConditionOptionId
	 */
	public BCcDataId getProtocolBaseConditionOptionId() {
		return protocolBaseConditionOptionId;
	}

	/**
	 * @return protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * @param aProtocolBaseCondition protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return external car model option
	 */
	public BCcExternalCarModelOptionEO getExternalCarModelOption() {
		return externalCarModelOption;
	}

	/**
	 * @param aExternalCarModelOption external car model option
	 */
	public void setExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOption) {
		externalCarModelOption = aExternalCarModelOption;
	}

	/**
	 * @return discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return discount amount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @param aDiscountAmount discount amount
	 */
	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		discountAmount = aDiscountAmount;
	}
}
