package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelOptionEO}
 * </p>
 * <p>
 * Description: Car model option EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2021 12:03 PM
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelOptionEO extends BCcCommonPersistentEO implements BCiSortableEO, BCiCarModelDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId carModelOptionId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	private BCcCarModelTransactionEO carModelTransaction;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE)
	private BCcExternalCarModelOptionEO externalCarModelOption;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MINIMAL_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MINIMAL_PRICE_PRECISION, scale = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MINIMAL_PRICE_SCALE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MINIMAL_PRICE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MINIMAL_PRICE_NULLABLE)
	private BigDecimal minimalPrice;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MAXIMAL_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MAXIMAL_PRICE_PRECISION, scale = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MAXIMAL_PRICE_SCALE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MAXIMAL_PRICE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.MAXIMAL_PRICE_NULLABLE)
	private BigDecimal maximalPrice;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcCarModelOptionEO}
	 */
	public BCcCarModelOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelOptionId();
	}

	/**
	 * @return car model option id
	 */
	public BCcDataId getCarModelOptionId() {
		return carModelOptionId;
	}

	/**
	 * @return car model
	 */
	@Override
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return car model transaction
	 */
	@Override
	public BCcCarModelTransactionEO getCarModelTransaction() {
		return carModelTransaction;
	}

	/**
	 * @param aCarModelTransaction car model transaction
	 */
	public void setCarModelTransaction(BCcCarModelTransactionEO aCarModelTransaction) {
		carModelTransaction = aCarModelTransaction;
	}

	/**
	 * @return the externalCarModelOption
	 */
	public BCcExternalCarModelOptionEO getExternalCarModelOption() {
		return externalCarModelOption;
	}

	/**
	 * @return the identifier of the external car model option
	 */
	public BCcDataId getExternalCarModelOptionId() {
		return externalCarModelOption == null ? null : externalCarModelOption.getExternalCarModelOptionId();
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
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
