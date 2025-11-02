package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCentralAccountForGridEO}
 * </p>
 * <p>
 * Description: Central account for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 14:18
 */
@Entity
@Table(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCentralAccountForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.CENTRAL_ACCOUNT_ID_FIELD_NAME, unique = true)
	private BCcDataId centralAccountId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.RRDI_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String rrdiNumber;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.WEBDAC_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String webdacNumber;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.ACCOUNT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String accountName;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.ACTOR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String actorType;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CENTRAL_ACCOUNT_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Override
	protected Object getBusinessKey() {
		return getCentralAccountId();
	}

	/**
	 * @return the centralAccountId
	 */
	public BCcDataId getCentralAccountId() {
		return centralAccountId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandantCode
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * @return the webdacNumber
	 */
	public String getWebdacNumber() {
		return webdacNumber;
	}

	/**
	 * @return the accountName
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * @return the actorType
	 */
	public String getActorType() {
		return actorType;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}
}
