package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelUpdateRuleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelEO}
 * </p>
 * <p>
 * Description: The protocol mass modification car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:55:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolMassModificationCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolMassModificationCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcProtocolUpdateMassModificationEO protocolMassOperation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_UPDATE_RULE_NULLABLE)
	@Type(type = BCcProtocolMassModificationCarModelUpdateRuleEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_UPDATE_RULE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.CAR_MODEL_UPDATE_RULE_NULLABLE)
	private BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_BASIS_TYPE_NULLABLE)
	@Type(type = BCcProtocolMassModificationCarModelDiscountBasisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_BASIS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_BASIS_TYPE_NULLABLE)
	private BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_EO.PROTOCOL_MASS_OPERATION_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolMassModificationCarModelDiscountReferenceEO> protocolMassModificationCarModelDiscountReferenceCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_EO.REFERENCE_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolMassModificationCarModelDiscountReferenceEO> referencedProtocolMassModificationCarModelDiscountReferenceCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelEO}
	 */
	public BCcProtocolMassModificationCarModelEO() {
		super();
	}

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
	 * @return the protocolMassOperation
	 */
	public BCcProtocolUpdateMassModificationEO getProtocolMassOperation() {
		return protocolMassOperation;
	}

	/**
	 * @param aProtocolMassOperation the protocolMassOperation
	 */
	public void setProtocolMassOperation(BCcProtocolUpdateMassModificationEO aProtocolMassOperation) {
		protocolMassOperation = aProtocolMassOperation;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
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
	 * @return the protocolMassModificationCarModelDiscountReferenceCollection
	 */
	public Collection<BCcProtocolMassModificationCarModelDiscountReferenceEO> getProtocolMassModificationCarModelDiscountReferenceCollection() {
		return protocolMassModificationCarModelDiscountReferenceCollection;
	}

	/**
	 * @return the referencedProtocolMassModificationCarModelDiscountReferenceCollection
	 */
	public Collection<BCcProtocolMassModificationCarModelDiscountReferenceEO> getReferencedProtocolMassModificationCarModelDiscountReferenceCollection() {
		return referencedProtocolMassModificationCarModelDiscountReferenceCollection;
	}
}
