package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEmailEO}
 * </p>
 * <p>
 * Description: User role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.ENTITY_NAME)
public class BCcExternalMarketEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_MARKET_ID_NULLABLE, unique = true)
	private BCcDataId externalMarketId;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_MARKET_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	/**
	 * Constructs {@link BCcExternalMarketEO}
	 */
	public BCcExternalMarketEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalMarketId();
	}

	/**
	 * @return the externalMarketId
	 */
	public BCcDataId getExternalMarketId() {
		return externalMarketId;
	}

	/**
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * @return the market
	 */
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
	 * @return the externalDataIdent
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * @param aExternalDataIdent the externalDataIdent
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * @return the externalDataChangedAt
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * @param aExternalDataChangedAt the externalDataChangedAt
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

}
