package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelUpdateRuleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelTransactionEO}
 * </p>
 * <p>
 * Description: Protocol Mass Modification Car Model Transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.05.2024 17:08
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolMassModificationCarModelTransactionEO extends BCcCommonPersistentEO implements BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolMassModificationCarModelTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolMassModificationCarModelEO protocolMassModificationCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_UPDATE_RULE_NULLABLE)
	@Type(type = BCcProtocolMassModificationCarModelUpdateRuleEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_UPDATE_RULE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.CAR_MODEL_UPDATE_RULE_NULLABLE)
	private BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule;

	@Nullable(value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_BASIS_TYPE_NULLABLE)
	@Type(type = BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_BASIS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_BASIS_TYPE_NULLABLE)
	private BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType;

	@Nullable(value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * {@link BCcProtocolMassModificationCarModelTransactionEO}
	 */
	public BCcProtocolMassModificationCarModelTransactionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassModificationCarModelTransactionId();
	}

	/**
	 * @return the protocolMassModificationCarModelTransactionId
	 */
	public BCcDataId getProtocolMassModificationCarModelTransactionId() {
		return protocolMassModificationCarModelTransactionId;
	}

	/**
	 * @return the protocolMassModificationCarModel
	 */
	public BCcProtocolMassModificationCarModelEO getProtocolMassModificationCarModel() {
		return protocolMassModificationCarModel;
	}

	/**
	 * @param aProtocolMassModificationCarModel the protocolMassModificationCarModel
	 */
	public void setProtocolMassModificationCarModel(BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModel) {
		protocolMassModificationCarModel = aProtocolMassModificationCarModel;
	}

	/**
	 * @return the transactionEO
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction the transactionEO
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return the carModelUpdateRule
	 */
	public BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule() {
		return carModelUpdateRule;
	}

	/**
	 * @param aCarModelUpdateRule the carModelUpdateRule
	 */
	public void setCarModelUpdateRule(BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule) {
		carModelUpdateRule = aCarModelUpdateRule;
	}

	/**
	 * @return the discountBasisType
	 */
	public BCnProtocolMassModificationCarModelDiscountBasisType getDiscountBasisType() {
		return discountBasisType;
	}

	/**
	 * @param aDiscountBasisType the discountBasisType
	 */
	public void setDiscountBasisType(BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType) {
		discountBasisType = aDiscountBasisType;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount the discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}

}
