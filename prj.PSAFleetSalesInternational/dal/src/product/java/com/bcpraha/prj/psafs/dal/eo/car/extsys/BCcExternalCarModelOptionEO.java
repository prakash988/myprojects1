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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelOptionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelOptionEO}
 * </p>
 * <p>
 * Description: External car model option EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.01.2022 14:43
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelOptionEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiExternalCarModelData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelOptionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_NULLABLE)
	private BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategory;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_CODE_LENGTH)
	private String carModelOptionCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_NAME_LENGTH)
	private String carModelOptionName;

	@Type(type = BCcCarModelOptionTypeEnumUserType.PATH)
	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_TYPE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.CAR_MODEL_OPTION_TYPE_NULLABLE)
	private BCnCarModelOptionType carModelOptionType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.IS_IMPORTED_MANUALLY_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.IS_IMPORTED_MANUALLY_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.IS_IMPORTED_MANUALLY_NULLABLE)
	private boolean isImportedManually;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.INCOMPLETE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.INCOMPLETE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_ENTITY.INCOMPLETE_NULLABLE)
	private boolean incomplete;

	/**
	 * Constructs {@link BCcExternalCarModelOptionEO}
	 */
	public BCcExternalCarModelOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelOptionId();
	}

	/**
	 * @return the externalCarModelOptionId
	 */
	public BCcDataId getExternalCarModelOptionId() {
		return externalCarModelOptionId;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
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
	 * @return the externalCarModelOptionCategory
	 */
	public BCcExternalCarModelOptionCategoryEO getExternalCarModelOptionCategory() {
		return externalCarModelOptionCategory;
	}

	/**
	 * @param aExternalCarModelOptionCategory the externalCarModelOptionCategory
	 */
	public void setExternalCarModelOptionCategory(BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategory) {
		externalCarModelOptionCategory = aExternalCarModelOptionCategory;
	}

	/**
	 * @return the carModelOptionCode
	 */
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * @param aCarModelOptionCode the carModelOptionCode
	 */
	public void setCarModelOptionCode(String aCarModelOptionCode) {
		carModelOptionCode = aCarModelOptionCode;
	}

	/**
	 * @return the carModelOptionName
	 */
	public String getCarModelOptionName() {
		return carModelOptionName;
	}

	/**
	 * @param aCarModelOptionName the carModelOptionName
	 */
	public void setCarModelOptionName(String aCarModelOptionName) {
		carModelOptionName = aCarModelOptionName;
	}

	/**
	 * @return car model option type
	 */
	public BCnCarModelOptionType getCarModelOptionType() {
		return carModelOptionType;
	}

	/**
	 * @param aCarModelOptionType car model option type
	 */
	public void setCarModelOptionType(BCnCarModelOptionType aCarModelOptionType) {
		carModelOptionType = aCarModelOptionType;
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
	 * @return the importDate
	 */
	public Date getImportDate() {
		return importDate;
	}

	/**
	 * @param aImportDate the importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}

	/**
	 * @return the importedManually
	 */
	public boolean isImportedManually() {
		return isImportedManually;
	}

	/**
	 * @param aImportedManually the importedManually
	 */
	public void setImportedManually(boolean aImportedManually) {
		isImportedManually = aImportedManually;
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
