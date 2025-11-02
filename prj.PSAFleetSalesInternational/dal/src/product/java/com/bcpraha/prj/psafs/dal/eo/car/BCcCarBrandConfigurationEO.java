package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBrandConfigurationEO}
 * </p>
 * <p>
 * Description: Car brand configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 13.12.2020 22:13:58
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBrandConfigurationEO extends BCcCommonPersistentEO implements BCiSortableEO, BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId carBrandConfigurationId;

	@Nullable(BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.CAR_BRAND_ID_NULLABLE)
	private BCcCarBrandEO carBrand;

	@Nullable(BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BRAND_CONFIGURATION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcCarBrandConfigurationEO}
	 */
	public BCcCarBrandConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBrandConfigurationId();
	}

	/**
	 * @return the carBrandConfigurationId
	 */
	public BCcDataId getCarBrandConfigurationId() {
		return carBrandConfigurationId;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return the carBrand
	 */
	public BCcCarBrandEO getCarBrand() {
		return carBrand;
	}

	/**
	 * @param aCarBrand the carBrand
	 */
	public void setCarBrand(BCcCarBrandEO aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * @return the sortOrder
	 */
	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
