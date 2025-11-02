package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDealerBusinessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcSalesAreaTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesAreaForGridEO}
 * </p>
 * <p>
 * Description: Sales area for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2021 10:32
 */
@Entity
@Table(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcSalesAreaForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.SALES_AREA_ID_FIELD_NAME, unique = true)
	private BCcDataId salesAreaId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.SALES_AREA_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String salesAreaCode;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesAreaName;

	@Type(type = BCcSalesAreaTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.SALES_AREA_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnSalesAreaType salesAreaType;

	@Type(type = BCcDealerBusinessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.BUSINESS_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDealerBusinessType businessType;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.REGION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String regionCode;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.REGION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String regionName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId responsibleUserId;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.RESPONSIBLE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserName;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.IS_DEFAULT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDefault;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.ZONE_MANAGER_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String zoneManagerSalesAreaName;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.F2M_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String f2mLeaserSalesAreaName;

	@Column(name = BCcgMetadata.V_SALES_AREA_FOR_GRID_ENTITY.DEALER_SALES_AREA_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String dealerSalesAreaNames;

	/**
	 * {@link BCcSalesAreaForGridEO}
	 */
	public BCcSalesAreaForGridEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getSalesAreaId();
	}

	/**
	 * Gets sales area id.
	 *
	 * @return the sales area id
	 */
	public BCcDataId getSalesAreaId() {
		return salesAreaId;
	}

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets mandant id.
	 *
	 * @return the mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * Gets market mandant id.
	 *
	 * @return the market mandant id
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets sales area code.
	 *
	 * @return the sales area code
	 */
	public String getSalesAreaCode() {
		return salesAreaCode;
	}

	/**
	 * Gets sales area name.
	 *
	 * @return the sales area name
	 */
	public String getSalesAreaName() {
		return salesAreaName;
	}

	/**
	 * @return sales area type
	 */
	public BCnSalesAreaType getSalesAreaType() {
		return salesAreaType;
	}

	/**
	 * @return the businessType
	 */
	public BCnDealerBusinessType getBusinessType() {
		return businessType;
	}

	/**
	 * @return the regionCode
	 */
	public String getRegionCode() {
		return regionCode;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * Gets responsible user id.
	 *
	 * @return the responsible user id
	 */
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	/**
	 * Gets responsible user name.
	 *
	 * @return the responsible user name
	 */
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return zone manager (master) sales area name
	 */
	public String getZoneManagerSalesAreaNames() {
		return zoneManagerSalesAreaName;
	}

	/**
	 * @return f2m leaser (master) sales area name
	 */
	public String getF2mLeaserSalesAreaNames() {
		return f2mLeaserSalesAreaName;
	}

	/**
	 * @return dealer (slave) sales area names
	 */
	public String getDealerSalesAreaName() {
		return dealerSalesAreaNames;
	}
}
