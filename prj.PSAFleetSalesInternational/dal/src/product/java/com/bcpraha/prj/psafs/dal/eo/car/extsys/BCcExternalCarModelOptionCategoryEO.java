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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelOptionCategoryEO}
 * </p>
 * <p>
 * Description: External car model option category EO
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
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelOptionCategoryEO extends BCcCommonPersistentEO
		implements BCiMarketMandantDependentEO, BCiExternalCarModelData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelOptionCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_CODE_LENGTH)
	private String carModelOptionCategoryCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.CAR_MODEL_OPTION_CATEGORY_NAME_LENGTH)
	private String carModelOptionCategoryName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.INCOMPLETE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.INCOMPLETE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_OPTION_CATEGORY_ENTITY.INCOMPLETE_NULLABLE)
	private boolean incomplete;

	/**
	 * Constructs {@link BCcExternalCarModelOptionCategoryEO}
	 */
	public BCcExternalCarModelOptionCategoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelOptionCategoryId();
	}

	/**
	 * @return the externalCarModelOptionCategoryId
	 */
	public BCcDataId getExternalCarModelOptionCategoryId() {
		return externalCarModelOptionCategoryId;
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
	 * @return the carModelOptionCategoryCode
	 */
	public String getCarModelOptionCategoryCode() {
		return carModelOptionCategoryCode;
	}

	/**
	 * @param aCarModelOptionCategoryCode the carModelOptionCategoryCode
	 */
	public void setCarModelOptionCategoryCode(String aCarModelOptionCategoryCode) {
		carModelOptionCategoryCode = aCarModelOptionCategoryCode;
	}

	/**
	 * @return the carModelOptionCategoryName
	 */
	public String getCarModelOptionCategoryName() {
		return carModelOptionCategoryName;
	}

	/**
	 * @param aCarModelOptionCategoryName the carModelOptionCategoryName
	 */
	public void setCarModelOptionCategoryName(String aCarModelOptionCategoryName) {
		carModelOptionCategoryName = aCarModelOptionCategoryName;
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
