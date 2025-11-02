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
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarBrandEO}
 * </p>
 * <p>
 * Description: External car brand EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2023 9:19
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarBrandEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_ID_NULLABLE, unique = true)
	private BCcDataId externalCarBrandId;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.CAR_BRAND_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.CAR_BRAND_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.CAR_BRAND_ID_NULLABLE)
	private BCcCarBrandEO carBrand;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_BRAND_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	/**
	 * {@link BCcExternalCarBrandEO}
	 */
	public BCcExternalCarBrandEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarBrandId();
	}

	/**
	 * Gets external car brand id.
	 *
	 * @return the external car brand id
	 */
	public BCcDataId getExternalCarBrandId() {
		return externalCarBrandId;
	}

	/**
	 * Gets car brand.
	 *
	 * @return the car brand
	 */
	public BCcCarBrandEO getCarBrand() {
		return carBrand;
	}

	/**
	 * Sets car brand.
	 *
	 * @param aCarBrand the car brand
	 */
	public void setCarBrand(BCcCarBrandEO aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * Gets external system.
	 *
	 * @return the external system
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * Sets external system.
	 *
	 * @param aExternalSystem the external system
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * Gets market.
	 *
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * Sets market.
	 *
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * Gets external data ident.
	 *
	 * @return the external data ident
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * Sets external data ident.
	 *
	 * @param aExternalDataIdent the external data ident
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * Gets external data changed at.
	 *
	 * @return the external data changed at
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * Sets external data changed at.
	 *
	 * @param aExternalDataChangedAt the external data changed at
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}
}
