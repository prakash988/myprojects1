package com.bcpraha.prj.psafs.dal.eo.car.extsys;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarLineEO}
 * </p>
 * <p>
 * Description: External car line EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2018 17:19
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarLineEO extends BCcCommonPersistentEO
		implements BCiMarketMandantDependentEO, BCiExternalCarModelAttributeEO, BCiExternalCarModelData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.EXTERNAL_CAR_LINE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE, unique = true)
	private BCcDataId externalCarLineId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_CODE_LENGTH)
	private String carLineCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.CAR_LINE_NAME_LENGTH)
	private String carLineName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.INCOMPLETE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.INCOMPLETE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.INCOMPLETE_NULLABLE)
	private boolean incomplete;

	/**
	 * Constructs {@link BCcExternalCarLineEO}
	 */
	public BCcExternalCarLineEO() {
		super();
	}

	/**
	 * @return the business key
	 */
	@Override
	protected Object getBusinessKey() {
		return getExternalCarLineId();
	}

	/**
	 * Gets externalCarLineId
	 *
	 * @return value of externalCarLineId
	 */
	public BCcDataId getExternalCarLineId() {
		return externalCarLineId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets carLineCode
	 *
	 * @param aCarLineCode carLineCode
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	/**
	 * Gets carLineName
	 *
	 * @return value of carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * Sets carLineName
	 *
	 * @param aCarLineName carLineName
	 */
	public void setCarLineName(String aCarLineName) {
		carLineName = aCarLineName;
	}

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sortOrder
	 *
	 * @param aSortOrder sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets importDate
	 *
	 * @return value of importDate
	 */
	@Override
	public Date getImportDate() {
		return importDate;
	}

	@Override
	public String getAttributeCode() {
		return getCarLineCode();
	}

	@Override
	public String getAttributeName() {
		return getCarLineName();
	}

	/**
	 * Sets import date
	 *
	 * @param aImportDate importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}

	/**
	 * @return the incomplete
	 */
	public boolean isIncomplete() {
		return incomplete;
	}

	/**
	 * @param aIncomplete the incomplete
	 */
	public void setIncomplete(boolean aIncomplete) {
		incomplete = aIncomplete;
	}
}
