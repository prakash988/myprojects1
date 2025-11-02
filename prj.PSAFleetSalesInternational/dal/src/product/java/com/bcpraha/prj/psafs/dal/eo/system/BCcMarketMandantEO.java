package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcMarketMandantEO}</p>
 * <p>Description: Market Mandant EO</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.7.2020 14:54:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.ENTITY_NAME)
public class BCcMarketMandantEO extends BCcCommonPersistentEO implements BCiMarketDependentEO, BCiMandantDependentEO, BCiPsafsSsoMandant {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Nullable(BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_ID_NULLABLE, insertable = false, updatable = false)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MANDANT_ID_NULLABLE, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.EXTERNAL_MANDANT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.EXTERNAL_MANDANT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.EXTERNAL_MANDANT_CODE_NULLABLE, length = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.EXTERNAL_MANDANT_CODE_LENGTH, insertable = false, updatable = false)
	private String externalMandantCode;

	/**
	 * Constructs {@link BCcMarketMandantEO}
	 */
	public BCcMarketMandantEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getMarketMandantId();
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @return the mandant
	 */
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @return the externalMandantCode
	 */
	public String getExternalMandantCode() {
		return externalMandantCode;
	}

	@Override
	public String getSsoMandantCode() {
		return getExternalMandantCode();
	}
}
