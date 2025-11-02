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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelOptionTransactionEO}
 * </p>
 * <p>
 * Description: protocol car model option transaction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2021 1:57 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCarModelOptionTransactionEO extends BCcCommonPersistentEO
		implements BCiTransactionalDataEO, BCiCarModelOptionAssignableTransactionEO<BCcProtocolCarModelOptionEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolCarModelOptionTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_TRN_ID_NULLABLE)
	private BCcProtocolCarModelTransactionEO protocolCarModelTransaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcCarModelOptionEO carModelOption;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.PROTOCOL_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcProtocolCarModelOptionEO protocolCarModelOption;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.DISCOUNT_AMOUNT_NULLABLE)
	private BigDecimal discountAmount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_OPTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolCarModelOptionTransactionEO}
	 */
	public BCcProtocolCarModelOptionTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelOptionTransactionId();
	}

	/**
	 * @return protocol car model option transaction
	 */
	public BCcDataId getProtocolCarModelOptionTransactionId() {
		return protocolCarModelOptionTransactionId;
	}

	/**
	 * @return protocol car model
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * @param aProtocolCarModel protocol car model
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
	}

	/**
	 * @return protocol car model transaction
	 */
	public BCcProtocolCarModelTransactionEO getProtocolCarModelTransaction() {
		return protocolCarModelTransaction;
	}

	/**
	 * @param aProtocolCarModelTransaction protocol car model transaction
	 */
	public void setProtocolCarModelTransaction(BCcProtocolCarModelTransactionEO aProtocolCarModelTransaction) {
		protocolCarModelTransaction = aProtocolCarModelTransaction;
	}

	/**
	 * @return car model option
	 */
	public BCcCarModelOptionEO getCarModelOption() {
		return carModelOption;
	}

	/**
	 * @param aCarModelOption car model option
	 */
	public void setCarModelOption(BCcCarModelOptionEO aCarModelOption) {
		carModelOption = aCarModelOption;
	}

	/**
	 * @return protocol car model option
	 */
	public BCcProtocolCarModelOptionEO getProtocolCarModelOption() {
		return protocolCarModelOption;
	}

	/**
	 * @param aProtocolCarModelOption protocol car model option
	 */
	public void setProtocolCarModelOption(BCcProtocolCarModelOptionEO aProtocolCarModelOption) {
		protocolCarModelOption = aProtocolCarModelOption;
	}

	@Override
	public BCcProtocolCarModelOptionEO getCarModelOptionAssignableEntity() {
		return getProtocolCarModelOption();
	}

	@Override
	public void setCarModelOptionAssignableEntity(BCcProtocolCarModelOptionEO aCarModelOptionAssignableEntity) {
		setProtocolCarModelOption(aCarModelOptionAssignableEntity);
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
	 * @return selected
	 */
	public Boolean getSelected() {
		return isSelected;
	}

	/**
	 * @param aSelected selected
	 */
	public void setSelected(Boolean aSelected) {
		isSelected = aSelected;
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

	/**
	 * @return original change date
	 */
	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate original change date
	 */
	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}

}
