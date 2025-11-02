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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelReferenceType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelReferenceTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO}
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO extends BCcCommonPersistentEO implements
		BCiTransactionalDataEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolMassModificationCarModelDiscountReferenceTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolMassModificationCarModelEO protocolMassOperationCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolMassModificationCarModelEO referenceCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_TYPE_NULLABLE)
	@Type(type = BCcProtocolMassModificationCarModelReferenceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.REFERENCE_TYPE_NULLABLE)
	private BCnProtocolMassModificationCarModelReferenceType referenceType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PRIORITY_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PRIORITY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.PRIORITY_NULLABLE)
	private Integer priority;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REF_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO}
	 */
	public BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassModificationCarModelDiscountReferenceTransactionId();
	}

	/**
	 * @return the protocolMassModificationCarModelId
	 */
	public BCcDataId getProtocolMassModificationCarModelDiscountReferenceTransactionId() {
		return protocolMassModificationCarModelDiscountReferenceTransactionId;
	}

	/**
	 * @return the protocolMassOperationCarModel
	 */
	public BCcProtocolMassModificationCarModelEO getProtocolMassOperationCarModel() {
		return protocolMassOperationCarModel;
	}

	/**
	 * @param aProtocolMassOperationCarModel the protocolMassOperationCarModel
	 */
	public void setProtocolMassOperationCarModel(BCcProtocolMassModificationCarModelEO aProtocolMassOperationCarModel) {
		protocolMassOperationCarModel = aProtocolMassOperationCarModel;
	}

	/**
	 * @return the referenceCarModel
	 */
	public BCcProtocolMassModificationCarModelEO getReferenceCarModel() {
		return referenceCarModel;
	}

	/**
	 * @param aReferenceCarModel the referenceCarModel
	 */
	public void setReferenceCarModel(BCcProtocolMassModificationCarModelEO aReferenceCarModel) {
		referenceCarModel = aReferenceCarModel;
	}

	/**
	 * @return transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return the referenceType
	 */
	public BCnProtocolMassModificationCarModelReferenceType getReferenceType() {
		return referenceType;
	}

	/**
	 * @param aReferenceType the referenceType
	 */
	public void setReferenceType(BCnProtocolMassModificationCarModelReferenceType aReferenceType) {
		referenceType = aReferenceType;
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
	 * @return the selected
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * @param aSelected the selected
	 */
	public void setSelected(boolean aSelected) {
		isSelected = aSelected;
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
	 * @return the priority
	 */
	public Integer getPriority() {
		return priority;
	}

	/**
	 * @param aPriority the priority
	 */
	public void setPriority(Integer aPriority) {
		priority = aPriority;
	}

	/**
	 * @return is deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted is deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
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
