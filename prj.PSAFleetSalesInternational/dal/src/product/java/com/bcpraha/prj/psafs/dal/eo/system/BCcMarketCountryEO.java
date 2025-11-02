package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcMarketCountryEO}</p>
 * <p>Description: Market Country EO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.7.2020 14:54:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.ENTITY_NAME)
public class BCcMarketCountryEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_COUNTRY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_COUNTRY_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_COUNTRY_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId marketCountryId;

	@Nullable(BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.MARKET_ID_NULLABLE, insertable = false, updatable = false)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.COUNTRY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.COUNTRY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.COUNTRY_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_COUNTRY_ENTITY.COUNTRY_ID_NULLABLE, insertable = false, updatable = false)
	private BCcCountryEO country;

	/**
	 * Constructs {@link BCcMarketCountryEO}
	 */
	public BCcMarketCountryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getMarketCountryId();
	}

	/**
	 * @return the marketCountryId
	 */
	public BCcDataId getMarketCountryId() {
		return marketCountryId;
	}

	/**
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @return the country
	 */
	public BCcCountryEO getCountry() {
		return country;
	}
}
